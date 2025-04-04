package com.android.bitshredder.screens.main

import android.content.Context
import android.text.format.Formatter
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.android.bitshredder.R
import com.android.bitshredder.shredder.ShredTarget
import com.android.bitshredder.ui.buttons.AppElevatedButton
import com.android.bitshredder.ui.dialogs.AlgorithmSelectorDialog
import com.android.bitshredder.ui.theme.BackgroundColor
import com.android.bitshredder.ui.theme.GreenColor
import com.android.bitshredder.ui.theme.Poppins
import com.android.bitshredder.utils.ExplorerUtil
import com.android.bitshredder.viewmodels.ExplorerViewModel
import com.android.bitshredder.viewmodels.UiEvent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

@Composable
@Preview
fun FileExplorerScreen(
    onBackClicked: (() -> Unit)? = null,
    onShred: ((ShredTarget.FileShred) -> Unit)? = null
) {
    val context: Context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val mViewModel: ExplorerViewModel = viewModel()
    val loading = mViewModel.loading.collectAsStateWithLifecycle()
    val files = mViewModel.files.collectAsStateWithLifecycle()
    val selectedFiles = mViewModel.selectedFiles.collectAsStateWithLifecycle()
    val showAlgorithmDialog = mViewModel.showAlgorithmDialog.collectAsStateWithLifecycle()
    val editState = mViewModel.editState.collectAsStateWithLifecycle()
    val isAllSelected = mViewModel.isAllSelected.collectAsStateWithLifecycle()

    BackHandler {
        if (editState.value) {
            mViewModel.disableEdit()
        } else {
            mViewModel.goPrev()
        }
    }

    LaunchedEffect(Unit) {
        coroutineScope.launch {
            mViewModel.channel.collectLatest {
                when (it) {
                    UiEvent.Back -> {
                        onBackClicked?.invoke()
                    }
                }
            }
        }
    }

    if (showAlgorithmDialog.value) {
        AlgorithmSelectorDialog(
            onDismissRequest = {
                mViewModel.hideAlgorithmSelectionDialog()
            },
            onAlgorithmSelect = { algorithm ->
                onShred?.invoke(ShredTarget.FileShred(selectedFiles.value, algorithm))
                mViewModel.hideAlgorithmSelectionDialog()
            }
        )
    }

    Scaffold(
        containerColor = BackgroundColor
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                IconButton(
                    onClick = {
                        onBackClicked?.invoke()
                    }
                ) {
                    Image(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        colorFilter = ColorFilter.tint(color = Color.Black),
                        contentDescription = null
                    )
                }

                Text(
                    text = "File Explorer",
                    fontFamily = Poppins,
                    fontSize = 24.sp
                )

                Spacer(
                    modifier = Modifier.weight(1f)
                )

                if (editState.value) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Text(
                            text = "All",
                            color = Color.DarkGray,
                            fontFamily = Poppins,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Normal
                        )

                        Checkbox(
                            modifier = Modifier.size(20.dp),
                            checked = isAllSelected.value,
                            onCheckedChange = {
                                mViewModel.toggleAllFiles()
                            },
                            colors = CheckboxDefaults.colors(
                                checkedColor = GreenColor
                            )
                        )
                    }
                } else {
                    if (loading.value) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = GreenColor,
                            strokeWidth = 3.dp,
                            strokeCap = StrokeCap.Round,
                            trackColor = Color.LightGray
                        )
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 100.dp)
                    ) {
                        items(files.value.count()) { index ->
                            val file = files.value[index]
                            val isSelected = selectedFiles.value.contains(file)

                            FileItem(
                                file = file,
                                isSelected = isSelected,
                                onClick = {
                                    if (editState.value) {
                                        mViewModel.toggleFile(file)
                                        return@FileItem
                                    }

                                    if (file.isDirectory) {
                                        mViewModel.openDirectory(file)
                                    }
                                },
                                onLongClicked = {
                                    if (editState.value) {
                                        mViewModel.toggleFile(file)
                                        return@FileItem
                                    }

                                    mViewModel.toggleEditState(file)
                                },
                                showEdit = editState.value
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                ) {
                    AnimatedVisibility(visible = editState.value, enter = slideInVertically(
                        animationSpec = tween(200),
                        initialOffsetY = { it * 3 }
                    ), exit = slideOutVertically(
                        animationSpec = tween(200),
                        targetOffsetY = { it * 3 }
                    )) {
                        AppElevatedButton(
                            modifier = Modifier
                                .padding(20.dp)
                                .fillMaxWidth()
                                .height(50.dp),
                            text = "Shred (${selectedFiles.value.count()}) files",
                            onClick = {
                                if (selectedFiles.value.isEmpty()) {
                                    Toast.makeText(
                                        context,
                                        "Please any file to continue",
                                        Toast.LENGTH_LONG
                                    ).show()
                                } else {
                                    mViewModel.showAlgorithmDialog()
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun FileItem(
    modifier: Modifier = Modifier,
    file: File,
    isSelected: Boolean = false,
    showEdit: Boolean = false,
    onClick: (() -> Unit)? = null,
    onLongClicked: (() -> Unit)? = null
) {
    val context: Context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val fileSize = remember(file) {
        mutableStateOf("")
    }
    val icon = remember(file) {
        if (file.isDirectory) R.drawable.folder_icon else R.drawable.file_icon
    }

    LaunchedEffect(file) {
        coroutineScope.launch {
            val formattedFileSize: String
            withContext(Dispatchers.IO) {
                formattedFileSize =
                    Formatter.formatFileSize(
                        context.applicationContext,
                        ExplorerUtil.getFileSize(file)
                    )
            }

            fileSize.value = formattedFileSize
        }
    }


    Row(
        modifier = modifier
            .fillMaxWidth()
            .combinedClickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(),
                enabled = true,
                onClick = {
                    onClick?.invoke()
                },
                onLongClick = {
                    onLongClicked?.invoke()
                },
            )
            .indication(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple()
            )
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Image(
            modifier = Modifier.size(32.dp),
            painter = painterResource(icon),
            contentDescription = null,
            colorFilter = ColorFilter.tint(
                color = if (file.isDirectory) Color(0xFFE3A12A) else Color.DarkGray
            )
        )

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(
                text = file.name,
                fontFamily = Poppins,
                fontSize = 16.sp,
                color = Color.DarkGray
            )

            Text(
                text = fileSize.value,
                fontFamily = Poppins,
                fontSize = 12.sp
            )
        }




        if (showEdit) {
            Checkbox(
                modifier = Modifier.size(20.dp),
                checked = isSelected,
                onCheckedChange = {
                    onClick?.invoke()
                },
                colors = CheckboxDefaults.colors(
                    checkedColor = GreenColor
                )
            )
        }
    }
}