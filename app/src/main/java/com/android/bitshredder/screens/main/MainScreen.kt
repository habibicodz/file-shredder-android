package com.android.bitshredder.screens.main

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.bitshredder.R
import com.android.bitshredder.ui.components.FreeSpaceComponent
import com.android.bitshredder.ui.dialogs.AppAlertDialog
import com.android.bitshredder.ui.theme.BackgroundColor
import com.android.bitshredder.ui.theme.Poppins

@Composable
@Preview
fun MainScreen(
    onSettingsClicked: (() -> Unit)? = null,
    formatedAvailableSpace: String = "",
    formattedTotalSpace: String = "",
    freeSpaceProgress: Float = 0.5f,
    onStartShredFreeSpace: (() -> Unit)? = null
) {
    val context = LocalContext.current

    var showShredFreeSpaceAsk by remember {
        mutableStateOf(false)
    }

    val appName by remember {
        mutableStateOf(
            context.applicationContext.getString(
                R.string.app_name
            )
        )
    }

    if (showShredFreeSpaceAsk) {
        AppAlertDialog(
            title = "Shred Free Space",
            description = "Overwrite free space to prevent deleted file recovery and enhance security. Proceed?",
            negativeButtonTitle = "Cancel",
            positiveButtonTitle = "Shred",
            onPositiveClicked = {
                onStartShredFreeSpace?.invoke()
                showShredFreeSpaceAsk = false
            },
            onNegativeClicked = {
                showShredFreeSpaceAsk = false
            },
            onDismissRequest = {
                showShredFreeSpaceAsk = false
            }
        )
    }

    Scaffold(
        containerColor = BackgroundColor
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Image(
                    modifier = Modifier
                        .size(24.dp),
                    imageVector = Icons.Filled.Menu,
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(color = Color.Black)
                )

                Text(
                    text = appName,
                    color = Color.Black,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = Poppins
                )

                IconButton(onClick = { onSettingsClicked?.invoke() }) {
                    Image(
                        modifier = Modifier
                            .size(30.dp),
                        imageVector = Icons.Filled.Settings,
                        contentDescription = null,
                        colorFilter = ColorFilter.tint(color = Color.Black)
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(
                    top = 10.dp,
                    bottom = 50.dp,
                    start = 10.dp,
                    end = 10.dp
                )
            ) {
                item {
                    FreeSpaceComponent(
                        formattedTotalSpace = formattedTotalSpace,
                        formattedFreeSpace = formatedAvailableSpace,
                        freeSpaceProgress = freeSpaceProgress,
                        onShredFreeSpaceClicked = {
                            showShredFreeSpaceAsk = true
                        }
                    )
                }
            }
        }
    }
}