package com.android.bitshredder.utils

import android.os.Environment
import java.io.File

object ExplorerUtil {
    fun getHomeDir(): File {
        return Environment.getExternalStorageDirectory()
    }

    fun List<File>.filterHiddenFiles(): List<File> {
        return filter { !it.name.startsWith(".") }
    }

    fun List<File>.sortForExplorer(): List<File> {
        return sortedWith(
            object : Comparator<File> {
                override fun compare(o1: File, o2: File): Int {
                    return if (!o1.isDirectory && o2.isDirectory) {
                        1
                    } else if (o1.isDirectory && !o2.isDirectory) {
                        -1
                    } else {
                        o1.name.compareTo(o2.name)
                    }
                }
            }
        )
    }

    fun getFiles(file: File, removeHiddenFiles: Boolean = false): List<File> {
        if (!file.isDirectory) {
            throw Exception("File is not a directory: ${file.absolutePath}")
        }
        val arrayList = ArrayList<File>()
        file.listFiles()?.let {
            arrayList.addAll(it)
        }

        return if (removeHiddenFiles) {
            arrayList.filter { !it.name.startsWith(".") }
        } else {
            arrayList
        }
    }

    fun getFileSize(file: File): Long {
        var fileSize = 0L

        if (file.isDirectory) {
            file.listFiles()?.forEach { file ->
                fileSize += getFileSize(file)
            }
        } else {
            fileSize = file.length()
        }

        return fileSize
    }
}