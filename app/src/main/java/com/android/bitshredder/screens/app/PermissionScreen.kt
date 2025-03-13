package com.android.bitshredder.screens.app

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.bitshredder.R
import com.android.bitshredder.ui.buttons.AppElevatedButton
import com.android.bitshredder.ui.theme.BackgroundColor
import com.android.bitshredder.ui.theme.Poppins
import com.android.bitshredder.ui.theme.PrimaryColor


@Preview
@Composable
fun PermissionScreen(
    canAskStorage: Boolean = true,
    onGrant: (() -> Unit)? = null
) {
    val context: Context = LocalContext.current
    val storagePermissionDescription = remember {
        context.applicationContext.getString(R.string.storage_permission_description)
    }

    Scaffold(
        containerColor = BackgroundColor,
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            modifier = Modifier.size(70.dp),
                            imageVector = Icons.Filled.Settings,
                            colorFilter = ColorFilter.tint(color = PrimaryColor),
                            contentDescription = null
                        )
                        Text(
                            modifier = Modifier.padding(top = 20.dp, bottom = 20.dp),
                            text = "Storage permission",
                            color = Color.Black,
                            fontWeight = FontWeight.Normal,
                            fontSize = 24.sp,
                            fontFamily = Poppins
                        )

                        Text(
                            text = storagePermissionDescription,
                            color = Color.Black,
                            fontWeight = FontWeight.Normal,
                            fontSize = 14.sp,
                            fontFamily = Poppins,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                AppElevatedButton(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally),
                    onClick = onGrant,
                    text = "Allow all files access",
                    containerColor = PrimaryColor,
                    contentColor = Color.White
                )
            }
        }
    }
}