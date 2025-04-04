package com.android.bitshredder.shredder

import kotlinx.serialization.Serializable

@Serializable
enum class ShredAlgorithm(val algoName: String, val cycles: Int) {
    ZERO_FILL("0x00 - Zero Fill", 1),
    FILL_0xFF("0xFF - Fill with 0xFF", 1),
}