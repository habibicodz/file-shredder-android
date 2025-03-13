package com.habibicodz.fileshredder.utils

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.habibicodz.fileshredder.R

object PreferenceUtil {
    fun getSharedPreferences(context: Context): SharedPreferences {
        val applicationContext: Context = context.applicationContext
        return applicationContext.getSharedPreferences(
            applicationContext.getString(R.string.app_shared_preference_name),
            Context.MODE_PRIVATE
        )
    }

    fun isWelcomeFinished(context: Context): Boolean {
        val applicationContext: Context = context.applicationContext
        return getSharedPreferences(applicationContext)
            .getBoolean(
                applicationContext.getString(R.string.is_welcome_finished_pref),
                false
            )
    }

    fun finishWelcome(context: Context) {
        val applicationContext: Context = context.applicationContext
        getSharedPreferences(applicationContext).edit {
            putBoolean(
                applicationContext.getString(R.string.is_welcome_finished_pref),
                true
            )
        }
    }
}