package com.android.bitshredder.utils

import android.os.Environment
import java.io.File

object DirUtil {
    fun getFreeSpaceFile(): File {
        val shredderDir = getFreeSpaceDir()
        return File(shredderDir, NameUtil.FREE_SPACE_FILE_NAME)
    }

    fun getFreeSpaceDir (): File {
        val externalStorage = Environment.getExternalStorageDirectory()
        val freeSpaceDir = File (externalStorage, NameUtil.FREE_SPACE_DIR_NAME)

        if (!freeSpaceDir.exists()) {
            freeSpaceDir.mkdirs()
        }

        return freeSpaceDir
    }

    fun deleteFreeSpaceDir() {
        val freeSpaceDir = getFreeSpaceDir()
        freeSpaceDir.listFiles()?.forEach { file ->
            file.delete()
        }
    }
}