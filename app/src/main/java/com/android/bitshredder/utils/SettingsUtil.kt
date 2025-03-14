package com.android.bitshredder.utils

import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Environment
import kotlin.math.acos

object SettingsUtil {
    const val NOTIFICATION_PERMISSION_CODE = 0xFF55EE

    fun isStorageGranted(context: Context): Boolean {
        val applicationContext = context.applicationContext

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            Environment.isExternalStorageManager()
        } else {
            applicationContext.checkSelfPermission(
                android.Manifest.permission.WRITE_EXTERNAL_STORAGE
            ) == PackageManager.PERMISSION_GRANTED
        }
    }

    fun isPostNotificationGranted(context: Context): Boolean {
        val applicationContext: Context = context.applicationContext

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            applicationContext.checkSelfPermission(
                android.Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    fun canAskPostNotificationPermission(context: Activity): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            !isPostNotificationGranted(context.applicationContext) && !context.shouldShowRequestPermissionRationale(
                android.Manifest.permission.POST_NOTIFICATIONS
            )
        } else {
            false
        }
    }
}