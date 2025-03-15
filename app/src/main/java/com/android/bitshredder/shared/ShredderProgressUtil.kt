package com.android.bitshredder.shared

import com.android.bitshredder.models.Shredder
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

object ShredderProgressUtil {
    var shredder: Shredder? = null
        private set


    val progressState = MutableStateFlow(0)
    val currentCycleState = MutableStateFlow(1)
    val totalCycles = MutableStateFlow(1)
    val algorithmTypeState = MutableStateFlow("0xFF")

    fun setShredder(sh: Shredder) {
        resetProgress()
        algorithmTypeState.value = sh.shredAlgorithm.algoName
        totalCycles.value = sh.shredAlgorithm.cycles
        shredder = sh
    }

    fun resetProgress() {
        progressState.value = 0
        currentCycleState.value = 0
        totalCycles.value = 0
        algorithmTypeState.value = ""
    }
}