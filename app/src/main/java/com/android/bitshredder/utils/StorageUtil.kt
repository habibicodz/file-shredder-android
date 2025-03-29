package com.android.bitshredder.utils

import android.os.Environment
import android.os.StatFs
import com.android.bitshredder.models.DeviceStorageInfo


object StorageUtil {
    fun getStorageInfo(): DeviceStorageInfo {
        val internalStorage = Environment.getDataDirectory()
        val statFs = StatFs(internalStorage.absolutePath)

        val blockSize = statFs.blockSizeLong
        val totalBlocks = statFs.blockCountLong
        val availableBlocks = statFs.availableBlocksLong

        val totalSpace = totalBlocks * blockSize // Total storage space
        val availableSpace = availableBlocks * blockSize // Available space
        val usedSpace = totalSpace - availableSpace

        return DeviceStorageInfo(
            totalSpace = totalSpace,
            freeSpace = availableSpace,
            usedSpace = usedSpace
        )
    }
}