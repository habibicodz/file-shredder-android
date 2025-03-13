package com.habibicodz.fileshredder.utils

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Environment

object SettingsUtil {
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
}