package com.android.bitshredder.viewmodels

import android.app.Application
import android.content.Context
import android.text.format.Formatter
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.android.bitshredder.utils.StorageUtil
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(
    application: Application
) : AndroidViewModel(application) {
    private val applicationContext: Context = application.applicationContext

    private val _storageInfo =
        MutableStateFlow(StorageUtil.getStorageInfo())
    val storageInfo = _storageInfo.asStateFlow()

    fun updateStorageInfo() {
        viewModelScope.launch(Dispatchers.IO) {
            delay(500)
            _storageInfo.update {
                StorageUtil.getStorageInfo()
            }
        }
    }
}