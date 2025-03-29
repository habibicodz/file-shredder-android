package com.android.bitshredder.shredder

import kotlinx.coroutines.flow.MutableStateFlow

object ShredderProgressRepository {
    var shredderType: ShredderType? = null
        private set


    val progressState = MutableStateFlow(0)
    val currentCycleState = MutableStateFlow(1)
    val totalCycles = MutableStateFlow(1)
    val algorithmTypeState = MutableStateFlow("0xFF")

    fun setShredder(sh: ShredderType) {
        resetProgress()
        algorithmTypeState.value = sh.shredAlgorithm.algoName
        totalCycles.value = sh.shredAlgorithm.cycles
        shredderType = sh
    }

    fun resetProgress() {
        progressState.value = 0
        currentCycleState.value = 0
        totalCycles.value = 0
        algorithmTypeState.value = ""
    }
}