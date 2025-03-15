package com.android.bitshredder.utils

import java.nio.ByteBuffer

object ByteUtil {
    fun ByteBuffer.fill(byte: Byte, size: Int) {
        put(ByteArray(size) { byte })
    }
}