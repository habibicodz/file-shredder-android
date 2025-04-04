package com.android.bitshredder.services

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import com.android.bitshredder.R

object ShredderNotificationUtil {
    private const val SHREDDER_CHANNEL_ID = "shredder_service_channel"
    const val NOTIFICATION_ID = 1

    fun updateNotification(context: Context, notificationManager: NotificationManager, progress: Int) {
        val applicationContext: Context = context.applicationContext

        notificationManager.notify(
            NOTIFICATION_ID, buildNotification(applicationContext, progress)
        )
    }

    fun buildNotification(
        context: Context,
        progress: Int
    ): Notification {
        return NotificationCompat
            .Builder(context, SHREDDER_CHANNEL_ID)
            .setForegroundServiceBehavior(NotificationCompat.FOREGROUND_SERVICE_IMMEDIATE)
            .setContentTitle("Shredding...")
            .setContentText("Progress: ${progress}%")
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setOngoing(true)
            .setWhen(0)
            .setChannelId(SHREDDER_CHANNEL_ID)
            .setProgress(100, progress, false)
            .build()
    }

    fun createNotificationChannel(context: Context) {
        val applicationContext: Context = context.applicationContext
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                SHREDDER_CHANNEL_ID,
                "ShreddingTask Service",
                NotificationManager.IMPORTANCE_LOW
            )

            val manager = applicationContext.getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }
}