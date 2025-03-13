package com.habibicodz.fileshredder.screens.app

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.habibicodz.fileshredder.ui.theme.BackgroundColor
import com.habibicodz.fileshredder.ui.theme.PrimaryColor
import com.habibicodz.fileshredder.ui.theme.PrimaryColorLight


@Preview
@Composable
fun PermissionScreen(
    canAskStorage: Boolean = true,
    onGrant: (() -> Unit)? = null
) {
    Scaffold(
        containerColor = BackgroundColor
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(
                    innerPadding
                )
                .fillMaxSize()
        ) {
            Column(
                modifier = Modifier.align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Image(
                    modifier = Modifier.size(80.dp),
                    imageVector = Icons.Filled.Settings,
                    colorFilter = ColorFilter.tint(
                        color = PrimaryColor
                    ),
                    contentDescription = null,
                )

                Text(
                    text = "Grant Storage Permission",
                    color = PrimaryColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                Button(
                    colors = ButtonDefaults.elevatedButtonColors(
                        containerColor = PrimaryColorLight, contentColor = PrimaryColor
                    ),
                    onClick = {
                        onGrant?.invoke()
                    }) {
                    Text("Grant", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
            }
        }
    }
}