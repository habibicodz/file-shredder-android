package com.android.bitshredder.shredder

import kotlinx.serialization.Serializable

@Serializable
enum class ShredAlgorithm(val algoName: String, val cycles: Int) {
    _0XFF("0xFF", 1),
    _0X00("0x00", 1)
}