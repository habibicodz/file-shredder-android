package com.android.bitshredder.shredder.concretes

import com.android.bitshredder.models.DeviceStorageInfo
import com.android.bitshredder.shredder.ShredAlgorithm
import com.android.bitshredder.shredder.ShredProgressManager
import com.android.bitshredder.shredder.ShredderUtil
import com.android.bitshredder.shredder.interfaces.ShreddingTask
import com.android.bitshredder.shredder.state.ShredProgressState
import com.android.bitshredder.utils.DirUtil
import com.android.bitshredder.utils.StorageUtil
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

class FreeSpaceShredTask(
    val progressManager: ShredProgressManager
) : ShreddingTask {
    private var startTime = System.currentTimeMillis()

    var freeSpaceFile: File = DirUtil.getFreeSpaceFile()
    var storageInfo: DeviceStorageInfo = StorageUtil.getStorageInfo()

    private fun initialize() {
        progressManager.updateProgress(
            progressState = ShredProgressState.Preparing
        )

        startTime = System.currentTimeMillis()
    }

    private suspend fun resetInfo() {
        withContext(Dispatchers.IO) {
            if (freeSpaceFile.exists()) {
                freeSpaceFile.delete()
            }
            delay(100)
            storageInfo = StorageUtil.getStorageInfo()
        }
    }

    override suspend fun shred(
        algorithm: ShredAlgorithm
    ) {
        initialize()

        withContext(Dispatchers.IO) {
            FileOutputStream(freeSpaceFile).use { outputStream ->
                outputStream.channel.use { writableChannel ->
                    when (algorithm) {
                        ShredAlgorithm.ZERO_FILL -> {
                            repeat(algorithm.cycles) { index ->
                                resetInfo()

                                ShredderUtil.createByteFile(
                                    filePath = freeSpaceFile.path,
                                    ofSize = storageInfo.freeSpace,
                                    onProgress = { percentage ->
                                        progressManager.updateProgress(
                                            progressState = ShredProgressState.Progress(
                                                algorithm = algorithm,
                                                currentCycle = index + 1,
                                                totalCycles = algorithm.cycles,
                                                timeElapsed = System.currentTimeMillis() - startTime,
                                                progressPercentage = percentage
                                            )
                                        )
                                    },
                                    byte = 0x00.toByte(),
                                    throttleTime = 500
                                )
                            }
                        }

                        ShredAlgorithm.FILL_0xFF -> {
                            repeat(algorithm.cycles) { index ->
                                resetInfo()

                                ShredderUtil.createByteFile(
                                    filePath = freeSpaceFile.path,
                                    ofSize = storageInfo.freeSpace,
                                    onProgress = { percentage ->
                                        progressManager.updateProgress(
                                            progressState = ShredProgressState.Progress(
                                                algorithm = algorithm,
                                                currentCycle = index + 1,
                                                totalCycles = algorithm.cycles,
                                                timeElapsed = System.currentTimeMillis() - startTime,
                                                progressPercentage = percentage
                                            )
                                        )
                                    },
                                    byte = 0xFF.toByte(),
                                    throttleTime = 500
                                )
                            }
                        }
                    }
                }
            }
        }

        cleanUp()
    }

    private suspend fun cleanUp() {
        withContext(Dispatchers.IO) {
            val freeSpaceFile = DirUtil.getFreeSpaceFile()
            if (freeSpaceFile.exists()) {
                freeSpaceFile.delete()
            }
        }
    }
}