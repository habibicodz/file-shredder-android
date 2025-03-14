package com.android.bitshredder.services

import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.IBinder
import com.android.bitshredder.models.jsonStringToShredder
import com.android.bitshredder.shared.ShredderProgressUtil
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ShredderService : Service() {
    private val coroutineScope = CoroutineScope(Dispatchers.IO)
    private val progressState = ShredderProgressUtil.progressState
    private val currentCycleState = ShredderProgressUtil.currentCycleState
    private val algorithmTypeState = ShredderProgressUtil.algorithmTypeState
    private lateinit var notificationManager: NotificationManager

    @Volatile
    private var isRunning = false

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
            progressState.collect { progress ->
                withContext(Dispatchers.Main) {
                    ShredderNotificationUtil.updateNotification(
                        context = this@ShredderService,
                        notificationManager = notificationManager,
                        progress = progress
                    )
                }
            }
        }
    }

    private fun startProgress(intent: Intent) {
        val shredBundle = intent.getBundleExtra("shred_bundle")
        if (shredBundle == null) {
            stopSelf()
            return
        }

        val shredder = shredBundle.getString("shredder_object")?.jsonStringToShredder()
        if (shredder == null) {
            stopSelf()
            return
        }

        isRunning = true
        coroutineScope.launch {
            repeat(100) { index ->
                delay(500)
                progressState.emit(
                    index + 1
                )
            }

            stopSelf()
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return if (isRunning) {
            START_NOT_STICKY
        } else {
            if (intent != null && intent.hasExtra("shred_bundle")) {
                startProgress(intent)
            } else {
                stopSelf()
            }

            START_NOT_STICKY
        }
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