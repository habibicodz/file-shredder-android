package com.android.bitshredder.shredder

import com.android.bitshredder.shredder.state.ShredProgressState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ShredProgressManager() {
    private val _progressState = MutableStateFlow<ShredProgressState>(ShredProgressState.Preparing)
    val progressState = _progressState.asStateFlow()

    init {
        resetProgress()
    }

    // Updates progress state
    fun updateProgress(
        progressState: ShredProgressState
    ) {
        _progressState.value = progressState
    }

    // Resets progress to preparing state
    fun resetProgress() {
        _progressState.value = ShredProgressState.Preparing
    }
}