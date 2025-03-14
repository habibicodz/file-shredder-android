package com.android.bitshredder.shared

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

object ShredderProgressUtil {
    val progressState = MutableStateFlow(0)
    val currentCycleState = MutableStateFlow(1)
    val totalCycles = MutableStateFlow(2)
    val algorithmTypeState = MutableStateFlow("0xFF")

    fun resetProgress() {
        progressState.update { 0 }
        currentCycleState.update { 0 }
        totalCycles.update { 0 }
        algorithmTypeState.update { "" }
    }
}