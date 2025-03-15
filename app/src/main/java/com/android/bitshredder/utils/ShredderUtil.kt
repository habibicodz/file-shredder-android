package com.android.bitshredder.utils

import com.android.bitshredder.enums.ShredAlgorithm
import com.android.bitshredder.utils.ByteUtil.fill
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.nio.ByteBuffer

object ShredderUtil {
    private const val DEFAULT_BUFFER_IN_BYTES: Long = (1024 * 1024) * 2

    suspend fun shredFreeSpace(
        algorithm: ShredAlgorithm,
        onProgress: ((Long, Long) -> Unit)? = null,
    ) {
        val shredderDir = DirUtil.getFreeSpaceDir()
        val freeSpaceFile = File(shredderDir, NameUtil.FREE_SPACE_FILE_NAME)
        if (freeSpaceFile.exists()) {
            freeSpaceFile.delete()
        }

        val storageInfo = StorageUtil.getStorageInfoInBytes()
        val freeSpace = storageInfo.first

        withContext(Dispatchers.IO) {
            FileOutputStream(freeSpaceFile).use { outputStream ->
                outputStream.channel.use { writableChannel ->
                    repeat(algorithm.cycles) { index ->
                        val currentCycle = index + 1

                        when (algorithm) {
                            ShredAlgorithm._0XFF -> {
                                val bufferSize = DEFAULT_BUFFER_IN_BYTES.coerceAtMost(freeSpace)
                                val byteBuffer = ByteBuffer.allocate(bufferSize.toInt())
                                var progressBytes = 0L

                                byteBuffer.fill(
                                    byte = 0xFF.toByte(),
                                    bufferSize.toInt()
                                )
                                byteBuffer.rewind()

                                while (progressBytes < freeSpace) {
                                    ensureActive()

                                    writableChannel.write(byteBuffer)
                                    byteBuffer.rewind()

                                    progressBytes += bufferSize
                                    onProgress?.invoke(progressBytes, freeSpace)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}