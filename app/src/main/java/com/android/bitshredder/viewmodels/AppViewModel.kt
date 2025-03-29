package com.android.bitshredder.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.android.bitshredder.shredder.ShredderType
import com.android.bitshredder.shredder.ShredderProgressRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class AppViewModel(
    application: Application
) : AndroidViewModel(application) {
    private val _appEventChannel = Channel<AppEvent>()
    val appEventChannel = _appEventChannel.receiveAsFlow()

    private val _isShredderServiceRunning = MutableStateFlow(false)
    val isShredderServiceRunning = _isShredderServiceRunning.asStateFlow()

    fun toggleShredderServiceRunning(boolean: Boolean) {
        viewModelScope.launch {
            _isShredderServiceRunning.emit(boolean)
        }
    }

    fun startShredding(shredderType: ShredderType) {
        viewModelScope.launch {
            ShredderProgressRepository.setShredder(shredderType)
            _appEventChannel.send(AppEvent.StartShredService)
        }
    }

    fun stopShredding() {
        viewModelScope.launch {
            _appEventChannel.send(AppEvent.StopShredService)
        }
    }

    sealed class AppEvent {
        data object StartShredService : AppEvent()
        data object StopShredService : AppEvent()
    }
}