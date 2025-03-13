package com.habibicodz.fileshredder.screens.app

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.habibicodz.fileshredder.ui.buttons.AppElevatedButton
import com.habibicodz.fileshredder.ui.theme.BackgroundColor
import com.habibicodz.fileshredder.ui.theme.PrimaryColor

@Composable
fun WelcomeScreen (
    onContinue: (() -> Unit)? = null,
) {
    Scaffold(
        containerColor = BackgroundColor,
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            Column (
                modifier = Modifier.align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "BitShredder",
                    color = PrimaryColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp,
                )

                AppElevatedButton(
                    onClick = onContinue,
                    text = "Continue"
                )
            }
        }
    }
}