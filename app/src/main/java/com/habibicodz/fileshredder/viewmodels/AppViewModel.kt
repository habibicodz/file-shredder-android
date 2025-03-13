package com.habibicodz.fileshredder.viewmodels

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.habibicodz.fileshredder.navgraph.app.AppNavGraph
import com.habibicodz.fileshredder.utils.PreferenceUtil
import com.habibicodz.fileshredder.utils.SettingsUtil
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AppViewModel(
    application: Application
) : AndroidViewModel(application) {
    private val applicationContext: Context = application.applicationContext

    private val _isStorageGranted = MutableStateFlow(false)

    private val _appNavGraph = MutableStateFlow<AppNavGraph>(AppNavGraph.Splash)
    val appNavGraph = _appNavGraph.asStateFlow()

    init {
        viewModelScope.launch(Dispatchers.IO) {
            delay(1000)
            loadAppScreen()
        }
    }

    fun finishWelcome() {
        viewModelScope.launch(Dispatchers.IO) {
            PreferenceUtil.finishWelcome(applicationContext)
            loadAppScreen()
        }
    }

    fun checkStoragePermission() {
        _isStorageGranted.update {
            SettingsUtil.isStorageGranted(applicationContext)
        }

        loadAppScreen()
    }

    private fun loadAppScreen() {
        viewModelScope.launch(Dispatchers.IO) {
            val newAppNavGraph = if (!PreferenceUtil.isWelcomeFinished(applicationContext)) {
                AppNavGraph.Welcome
            } else if (!SettingsUtil.isStorageGranted(applicationContext)) {
                AppNavGraph.Permission
            } else {
                AppNavGraph.Main
            }

            if (_appNavGraph.value != newAppNavGraph) {
                _appNavGraph.update {
                    newAppNavGraph
                }
            }
        }
    }
}