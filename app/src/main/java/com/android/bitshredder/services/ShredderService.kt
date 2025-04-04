package com.android.bitshredder.services

import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.IBinder
import com.android.bitshredder.shredder.SharedShredProgress
import com.android.bitshredder.shredder.ShredProgressManager
import com.android.bitshredder.shredder.ShredTarget
import com.android.bitshredder.shredder.concretes.FilesShredTask
import com.android.bitshredder.shredder.concretes.FreeSpaceShredTask
import com.android.bitshredder.shredder.state.ShredProgressState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.sample
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.time.Duration.Companion.milliseconds

class ShredderService : Service() {
    private var shredTarget: ShredTarget? = null
    private val coroutineScope = CoroutineScope(Dispatchers.Default)

    private lateinit var notificationManager: NotificationManager

    private var progressManager = ShredProgressManager()
    private val progressState = progressManager.progressState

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
            progressState.collectLatest { progress ->
                SharedShredProgress.shredProgressState.emit(progress)

                if (progress is ShredProgressState.Progress) {
                    withContext(Dispatchers.Main) {
                        ShredderNotificationUtil.updateNotification(
                            context = this@ShredderService,
                            notificationManager = notificationManager,
                            progress = progress.progressPercentage
                        )
                    }
                }
            }
        }
    }

    private fun startProgress() {
        SharedShredProgress.shredTarget?.let {
            shredTarget = it

            val task = when (it) {
                is ShredTarget.FreeSpaceShred -> {
                    FreeSpaceShredTask(progressManager)
                }

                is ShredTarget.FileShred -> {
                    FilesShredTask(files = it.files, progressManager)
                }
            }

            coroutineScope.launch {
                try {
                    task.shred(it.shredAlgorithm)
                } catch (e: Exception) {
                    e.printStackTrace()
                } finally {
                    stopSafely()
                }
            }

        } ?: {
            stopSafely()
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
        SharedShredProgress.resetProgress()
        stopSelf()
    }

    override fun onDestroy() {
        coroutineScope.coroutineContext.cancelChildren()
        isRunning = false
        SharedShredProgress.resetProgress()
        super.onDestroy()
    }

    private val binder = MyBinder()
    override fun onBind(intent: Intent?): IBinder = binder

    inner class MyBinder : Binder() {
        fun getService(): ShredderService = this@ShredderService
    }
}