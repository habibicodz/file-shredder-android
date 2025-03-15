package com.android.bitshredder.enums

import kotlinx.serialization.Serializable

@Serializable
enum class ShredAlgorithm(val algoName: String, val cycles: Int) {
    _0XFF("0xFF", 1)
}