package com.android.bitshredder.shredder

import com.android.bitshredder.utils.ByteUtil.fill
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.nio.ByteBuffer

object ShredderUtil {
    suspend fun createByteFile(
        filePath: String,
        ofSize: Long,
        byte: Byte,
        onProgress: ((Int) -> Unit)? = null,
        throttleTime: Long = 0
    ): File {
        return withContext(Dispatchers.IO) {
            val file = File(filePath)
            FileOutputStream(file).use { outputStream ->
                val bufferSize =
                    ShredderConstants.DEFAULT_BUFFER_IN_BYTES.coerceAtMost(ofSize)

                val buffer = ByteArray(bufferSize.toInt())
                buffer.fill(byte)

                var progressBytes = 0L
                onProgress?.invoke(0)
                var lastTime = System.currentTimeMillis()
                var lastResortedPercentage = 0
                while (progressBytes < ofSize) {
                    ensureActive()
                    outputStream.write(buffer)

                    progressBytes += bufferSize

                    val currentTime = System.currentTimeMillis()
                    if (throttleTime <= 0 || currentTime - lastTime >= throttleTime) {
                        val percentage = (progressBytes.toFloat() / ofSize.toFloat()) * 100

                        // Report the progress only when throttle interval is reached
                        onProgress?.invoke(percentage.toInt())

                        // Update the last progress time and reported percentage
                        lastTime = currentTime
                        lastResortedPercentage = percentage.toInt()
                    }
                }

                if (lastResortedPercentage != 100 && progressBytes == ofSize) {
                    onProgress?.invoke(100)
                }
            }

            file
        }
    }

//    suspend fun createByteFile(
//        filePath: String,
//        ofSize: Long,
//        byte: Byte,
//        onProgress: ((Int) -> Unit)? = null,
//        throttleTime: Long = 0
//    ): File {
//        return withContext(Dispatchers.IO) {
//            val file = File(filePath)
//            FileOutputStream(file).use { outputStream ->
//                outputStream.channel.use { writableChannel ->
//                    val bufferSize =
//                        ShredderConstants.DEFAULT_BUFFER_IN_BYTES.coerceAtMost(ofSize)
//                    val byteBuffer = ByteBuffer.allocate(bufferSize.toInt())
//                    var progressBytes = 0L
//
//                    byteBuffer.fill(byte, bufferSize.toInt())
//                    byteBuffer.rewind()
//
//                    onProgress?.invoke(0)
//
//                    var lastTime = System.currentTimeMillis()
//                    var lastResortedPercentage = 0
//
//                    while (progressBytes < ofSize) {
//                        ensureActive()
//
//                        writableChannel.write(byteBuffer)
//                        byteBuffer.rewind()
//
//                        progressBytes += bufferSize
//
//                        val currentTime = System.currentTimeMillis()
//                        if (throttleTime <= 0 || currentTime - lastTime >= throttleTime) {
//                            val percentage = (progressBytes.toFloat() / ofSize.toFloat()) * 100
//
//                            // Report the progress only when throttle interval is reached
//                            onProgress?.invoke(percentage.toInt())
//
//                            // Update the last progress time and reported percentage
//                            lastTime = currentTime
//                            lastResortedPercentage = percentage.toInt()
//                        }
//                    }
//
//                    if (lastResortedPercentage != 100 && progressBytes == ofSize) {
//                        onProgress?.invoke(100)
//                    }
//                }
//            }
//
//            file
//        }
//    }

    //Dummy shred file implementation
    suspend fun fillFile(
        file: File,
        byte: Byte,
        throttleTime: Long = 0,
        onProgress: ((Int) -> Unit)? = null,
    ) {
        withContext(Dispatchers.IO) {
            repeat(5) { index ->
                delay(throttleTime)

                val progress = ((index + 1).toFloat() / 5f) * 100
                onProgress?.invoke(progress.toInt())
            }
        }
    }
}