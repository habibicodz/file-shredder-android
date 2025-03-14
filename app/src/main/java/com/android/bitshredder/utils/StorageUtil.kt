package com.android.bitshredder.utils

import android.os.Environment
import android.os.StatFs


object StorageUtil {
    fun getTotalStorageInBytes(): Pair<Long, Long> {
        val internalStorage = Environment.getDataDirectory()
        val statFs = StatFs(internalStorage.absolutePath)

        val blockSize = statFs.blockSizeLong
        val totalBlocks = statFs.blockCountLong
        val availableBlocks = statFs.availableBlocksLong

        val totalSpace = totalBlocks * blockSize // Total storage space
        val availableSpace = availableBlocks * blockSize // Available space

        return Pair(availableSpace, totalSpace)
    }
}