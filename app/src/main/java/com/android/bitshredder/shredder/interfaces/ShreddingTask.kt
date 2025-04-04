package com.android.bitshredder.shredder.interfaces

import com.android.bitshredder.shredder.ShredAlgorithm

interface ShreddingTask {
    suspend fun shred (algorithm: ShredAlgorithm, )
}