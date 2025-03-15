package com.android.bitshredder.services

import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.IBinder
import android.util.Log
import com.android.bitshredder.enums.ShredAlgorithm
import com.android.bitshredder.models.Shredder
import com.android.bitshredder.shared.ShredderProgressUtil
import com.android.bitshredder.utils.DirUtil
import com.android.bitshredder.utils.ShredderUtil
import com.android.bitshredder.utils.StorageUtil
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.sample
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

class ShredderService : Service() {
    private var shredder: Shredder? = null
    private val coroutineScope = CoroutineScope(Dispatchers.Default)
    private val currentCycleState = ShredderProgressUtil.currentCycleState
    private val algorithmTypeState = ShredderProgressUtil.algorithmTypeState
    private lateinit var notificationManager: NotificationManager
    private val progressState = MutableStateFlow(Pair(0L, 0L))

    @Volatile
    private var isRunning = false

    @OptIn(FlowPreview::class)
    override fun onCreate() {
        super.onCreate()
        notificationManager = getSystemService(NotificationManager::class.java)

        ShredderNotificationUtil.createNotificationChannel(this)
        startForeground(
            ShredderNotificationUtil.NOTIFICATION_ID,
            ShredderNotificationUtil.buildNotification(
                this, 0
            )
        )

        coroutineScope.launch {
            progressState.sample(200.milliseconds).collectLatest { progress ->
                val progressPercent = ((progress.first.toFloat() / progress.second.toFloat()) * 100)
                ShredderProgressUtil.progressState.emit(progressPercent.toInt())

                withContext(Dispatchers.Main) {
                    ShredderNotificationUtil.updateNotification(
                        context = this@ShredderService,
                        notificationManager = notificationManager,
                        progress = progressPercent.toInt()
                    )
                }
            }
        }
    }

    private fun startProgress() {
        ShredderProgressUtil.shredder?.let {
            shredder = it

            when (it) {
                is Shredder.FreeSpaceShredder -> {
                    shredFreeSpace(it.shredAlgorithm)
                }
            }
        } ?: {
            stopSafely()
        }
    }

    private fun shredFreeSpace(shredAlgorithm: ShredAlgorithm) {
        coroutineScope.launch {
            val storageInfo = StorageUtil.getStorageInfoInBytes()
            progressState.emit(Pair(0L, storageInfo.first))

            try {
                ShredderUtil.shredFreeSpace(
                    algorithm = shredAlgorithm,
                    onProgress = { progress, total ->
                        coroutineScope.launch {
                            progressState.emit(Pair(progress, total))
                        }
                    }
                )
            } catch (e: CancellationException) {
                Log.d("analyze", "Cancellation Exception")
                e.printStackTrace()
            } catch (e: Exception) {
                Log.d("analyze", "Other IO Exception")
                e.printStackTrace()
            } finally {
                DirUtil.deleteFreeSpaceDir()
            }

            stopSelf()
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return if (isRunning) {
            START_NOT_STICKY
        } else {
            startProgress()
            START_NOT_STICKY
        }
    }

    fun stopSafely() {
        coroutineScope.coroutineContext.cancelChildren()
        isRunning = false
        ShredderProgressUtil.resetProgress()
        stopSelf()
    }

    override fun onDestroy() {
        coroutineScope.coroutineContext.cancelChildren()
        isRunning = false
        ShredderProgressUtil.resetProgress()
        super.onDestroy()
    }

    private val binder = MyBinder()
    override fun onBind(intent: Intent?): IBinder = binder

    inner class MyBinder : Binder() {
        fun getService(): ShredderService = this@ShredderService
    }
}