package com.android.bitshredder.models

import com.android.bitshredder.enums.ShredAlgorithm

sealed class Shredder(
    val shredAlgorithm: ShredAlgorithm,
    val cycles: Int = 1,
) {
    data class FreeSpaceShredder(val algorithm: ShredAlgorithm) : Shredder(algorithm, 1)
}