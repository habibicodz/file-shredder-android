package com.android.bitshredder.shredder

import com.android.bitshredder.shredder.state.ShredProgressState
import kotlinx.coroutines.flow.MutableStateFlow

object SharedShredProgress {
    var shredTarget: ShredTarget? = null
        private set

    val shredProgressState = MutableStateFlow<ShredProgressState>(ShredProgressState.Preparing)

    fun setShredder(sh: ShredTarget) {
        resetProgress()
        shredTarget = sh
    }

    fun resetProgress() {
        shredProgressState.value = ShredProgressState.Preparing
    }
}