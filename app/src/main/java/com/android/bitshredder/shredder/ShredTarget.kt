package com.android.bitshredder.shredder

import java.io.File

sealed class ShredTarget(
    val shredAlgorithm: ShredAlgorithm
) {
    data class FreeSpaceShred(val algorithm: ShredAlgorithm) : ShredTarget(algorithm)
    data class FileShred(val files: List<File>, val algorithm: ShredAlgorithm) :
        ShredTarget(algorithm)
}