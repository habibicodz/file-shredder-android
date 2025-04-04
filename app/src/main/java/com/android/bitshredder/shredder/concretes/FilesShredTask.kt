package com.android.bitshredder.shredder.concretes

import com.android.bitshredder.shredder.ShredAlgorithm
import com.android.bitshredder.shredder.ShredProgressManager
import com.android.bitshredder.shredder.ShredderUtil
import com.android.bitshredder.shredder.interfaces.ShreddingTask
import com.android.bitshredder.shredder.state.ShredProgressState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext
import java.io.File

class FilesShredTask(
    private val files: List<File>,
    val progressManager: ShredProgressManager
) : ShreddingTask {
    private val totalFiles: List<File> = listOf()

    private var startTime = System.currentTimeMillis()

    private val _currentFile = MutableStateFlow<File>(File(""))
    val currentFile = _currentFile.asStateFlow()

    private val _totalFilesCount = MutableStateFlow(files.size)
    val totalFilesCount = _totalFilesCount.asStateFlow()

    private val _shredderFilesCount = MutableStateFlow(0)
    val shredderFilesCount = _shredderFilesCount.asStateFlow()

    private suspend fun initialize() {
        progressManager.updateProgress(
            ShredProgressState.Preparing
        )
        _currentFile.update { files[0] }
        delay(1000)
        startTime = System.currentTimeMillis()
    }

    override suspend fun shred(algorithm: ShredAlgorithm) {
        initialize()

        withContext(Dispatchers.IO) {
            files.forEach { file ->
                ensureActive()

                when (algorithm) {
                    ShredAlgorithm.FILL_0xFF -> {
                        repeat(algorithm.cycles) { index ->
                            ShredderUtil.fillFile(
                                file,
                                0xFF.toByte(),
                                throttleTime = 500,
                                onProgress = { percentage ->
                                    progressManager.updateProgress(
                                        ShredProgressState.Progress(
                                            algorithm = algorithm,
                                            currentCycle = index + 1,
                                            totalCycles = algorithm.cycles,
                                            timeElapsed = System.currentTimeMillis() - startTime,
                                            progressPercentage = percentage
                                        )
                                    )
                                })
                        }
                    }

                    ShredAlgorithm.ZERO_FILL -> {
                        repeat(algorithm.cycles) { index ->
                            ShredderUtil.fillFile(
                                file,
                                0x00.toByte(),
                                throttleTime = 500,
                                onProgress = { percentage ->
                                    progressManager.updateProgress(
                                        ShredProgressState.Progress(
                                            algorithm = algorithm,
                                            currentCycle = index + 1,
                                            totalCycles = algorithm.cycles,
                                            timeElapsed = System.currentTimeMillis() - startTime,
                                            progressPercentage = percentage
                                        )
                                    )
                                })
                        }
                    }
                }

                file.delete()
            }
        }
    }
}
