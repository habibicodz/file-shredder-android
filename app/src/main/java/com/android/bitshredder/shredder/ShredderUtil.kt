package com.android.bitshredder.shredder

import com.android.bitshredder.utils.ByteUtil.fill
import com.android.bitshredder.utils.DirUtil
import com.android.bitshredder.utils.NameUtil
import com.android.bitshredder.utils.StorageUtil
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

        val storageInfo = StorageUtil.getStorageInfo()
        val freeSpace = storageInfo.freeSpace

        withContext(Dispatchers.IO) {
            FileOutputStream(freeSpaceFile).use { outputStream ->
                outputStream.channel.use { writableChannel ->
                    repeat(algorithm.cycles) {
                        when (algorithm) {
                            ShredAlgorithm._0XFF, ShredAlgorithm._0X00 -> {
                                val bufferSize = DEFAULT_BUFFER_IN_BYTES.coerceAtMost(freeSpace)
                                val byteBuffer = ByteBuffer.allocate(bufferSize.toInt())
                                var progressBytes = 0L

                                byteBuffer.fill(
                                    byte = if (algorithm == ShredAlgorithm._0XFF) 0xFF.toByte() else 0x00.toByte(),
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