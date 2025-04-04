package com.android.bitshredder.viewmodels

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.android.bitshredder.utils.ExplorerUtil
import com.android.bitshredder.utils.ExplorerUtil.sortForExplorer
import com.android.bitshredder.utils.PreferenceUtil
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.util.Stack

class ExplorerViewModel(
    application: Application
) : AndroidViewModel(application) {
    private val applicationContext: Context = application.applicationContext
    private val _dirs = Stack<File>()

    private val _loading = MutableStateFlow(true)
    val loading = _loading.asStateFlow()

    private val _files = MutableStateFlow<List<File>>(listOf())
    val files = _files.asStateFlow()

    private val _selectedFiles = MutableStateFlow<List<File>>(listOf())
    val selectedFiles = _selectedFiles.asStateFlow()

    private val _showAlgorithmDialog = MutableStateFlow(false)
    val showAlgorithmDialog = _showAlgorithmDialog.asStateFlow()

    private val _editState = MutableStateFlow(false)
    val editState = _editState.asStateFlow()

    private val _channel = Channel<UiEvent>()
    val channel = _channel.receiveAsFlow()

    private val _isAllSelected = MutableStateFlow(false)
    val isAllSelected = _isAllSelected.asStateFlow()

    init {
        openDirectory(ExplorerUtil.getHomeDir())

        viewModelScope.launch {
            launch {
                _selectedFiles.collectLatest { list ->
                    _isAllSelected.update {
                        list.size == _files.value.size
                    }
                }
            }
        }
    }

    fun toggleAllFiles() {
        _selectedFiles.update {
            if (_isAllSelected.value) {
                listOf()
            } else {
                _files.value
            }
        }
    }

    private fun loadFiles(file: File) {
        viewModelScope.launch {
            val canShowHiddenFiles = PreferenceUtil.canShowHiddenFilesInExplorer(applicationContext)
            _loading.emit(true)
            val list: List<File>

            withContext(Dispatchers.IO) {
                list = ExplorerUtil.getFiles(file, !canShowHiddenFiles).sortForExplorer()
            }

            _files.emit(list)
            _loading.emit(false)
        }
    }

    fun enableEdit() {
        _editState.update {
            true
        }
    }

    fun disableEdit() {
        _selectedFiles.update {
            listOf()
        }
        _editState.update {
            false
        }
    }

    fun showAlgorithmDialog() {
        _showAlgorithmDialog.update {
            true
        }
    }

    fun hideAlgorithmSelectionDialog() {
        _showAlgorithmDialog.update {
            false
        }
    }

    fun toggleFile(file: File) {
        viewModelScope.launch(Dispatchers.IO) {
            _selectedFiles.emit(_selectedFiles.value.toMutableList().also { list ->
                if (list.contains(file)) {
                    list.remove(file)
                } else {
                    list.add(file)
                }
            })
        }
    }

    fun toggleEditState(file: File?) {
        enableEdit()
        file?.let {
            toggleFile(it)
        }
    }

    fun openDirectory(file: File) {
        if (!file.isDirectory) {
            throw Exception("File is not a directory: ${file.absolutePath}")
        }

        _dirs.push(file)
        loadFiles(file)
    }

    fun goPrev() {
        viewModelScope.launch {
            if (_dirs.count() > 1) {
                _dirs.pop()
                loadFiles(_dirs.peek())
            } else {
                _channel.send(UiEvent.Back)
            }
        }
    }
}

sealed class UiEvent {
    data object Back : UiEvent()
}