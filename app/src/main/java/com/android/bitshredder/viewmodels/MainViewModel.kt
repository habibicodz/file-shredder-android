package com.android.bitshredder.viewmodels

import android.app.Application
import android.content.Context
import android.text.format.Formatter
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.android.bitshredder.utils.StorageUtil
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(
    application: Application
) : AndroidViewModel(application) {
    private val applicationContext: Context = application.applicationContext

    private val _storageInfo =
        MutableStateFlow(StorageUtil.getTotalStorageInBytes())
    val storageInfo = _storageInfo.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val freeSpaceProgress = _storageInfo.flatMapLatest { value ->
        MutableStateFlow(
            (value.first.toFloat() / value.second.toFloat())
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = _storageInfo.value.second.toFloat() / _storageInfo.value.first.toFloat()
    )

    @OptIn(ExperimentalCoroutinesApi::class)
    val formatedAvailableSpace = _storageInfo.flatMapLatest { value ->
        MutableStateFlow(
            Formatter.formatFileSize(
                applicationContext,
                value.first
            )
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = Formatter.formatFileSize(
            applicationContext,
            _storageInfo.value.first
        )
    )


    @OptIn(ExperimentalCoroutinesApi::class)
    val formatedTotalSpace = _storageInfo.flatMapLatest { value ->
        MutableStateFlow(
            Formatter.formatFileSize(
                applicationContext,
                value.second
            )
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = Formatter.formatFileSize(
            applicationContext,
            _storageInfo.value.second
        )
    )

    fun updateStorageInfo() {
        viewModelScope.launch(Dispatchers.IO) {
            _storageInfo.update {
                StorageUtil.getTotalStorageInBytes()
            }
        }
    }
}