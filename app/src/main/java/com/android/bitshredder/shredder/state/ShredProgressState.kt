package com.android.bitshredder.shredder.state

import com.android.bitshredder.shredder.ShredAlgorithm


sealed class ShredProgressState {
    data object Preparing : ShredProgressState()
    data class Progress(
        val algorithm: ShredAlgorithm = ShredAlgorithm.FILL_0xFF,
        val currentCycle: Int = 0,
        val totalCycles: Int = 0,
        val timeElapsed: Long = 0,
        val progressPercentage: Int = 0
    ) : ShredProgressState()

    data object Completed : ShredProgressState()
}