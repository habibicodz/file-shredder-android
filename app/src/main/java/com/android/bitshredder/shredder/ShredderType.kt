package com.android.bitshredder.shredder

sealed class ShredderType(
    val shredAlgorithm: ShredAlgorithm
) {
    data class FreeSpaceShredderType(val algorithm: ShredAlgorithm) : ShredderType(algorithm)
}