package com.android.bitshredder.screens.main

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.bitshredder.shredder.ShredderProgressRepository
import com.android.bitshredder.ui.buttons.AppElevatedButton
import com.android.bitshredder.ui.dialogs.AppAlertDialog
import com.android.bitshredder.ui.theme.BackgroundColor
import com.android.bitshredder.ui.theme.GreenColor
import com.android.bitshredder.ui.theme.OnBackgroundContainer
import com.android.bitshredder.ui.theme.Poppins
import com.android.bitshredder.ui.theme.RedColor
import com.android.bitshredder.ui.theme.TextColorOnBackground

@Composable
@Preview
fun ShredderProgressScreen(
    onCloseConfirmed: (() -> Unit)? = null
) {
    val shredderProgress by ShredderProgressRepository.progressState.collectAsStateWithLifecycle()
    val shredderProgressFloat by remember(shredderProgress) {
        mutableFloatStateOf(shredderProgress.toFloat() / 100f)
    }
    val shredderAnimatedProgress by animateFloatAsState(shredderProgressFloat)

    val currentCycle = ShredderProgressRepository.currentCycleState.collectAsStateWithLifecycle()
    val algorithmType = ShredderProgressRepository.algorithmTypeState.collectAsStateWithLifecycle()
    var showBackPrompt by remember { mutableStateOf(false) }

    BackHandler {
        showBackPrompt = !showBackPrompt
    }


    if (showBackPrompt) {
        AppAlertDialog(
            title = "Stop shredding?",
            positiveButtonTitle = "Stop",
            negativeButtonTitle = "No",
            highlightColor = RedColor,
            onPositiveClicked = {
                showBackPrompt = false
                onCloseConfirmed?.invoke()
            },
            onNegativeClicked = {
                showBackPrompt = false
            },
            onDismissRequest = {
                showBackPrompt = false
            },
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
                        showBackPrompt = true
                    }
                ) {
                    Image(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        colorFilter = ColorFilter.tint(color = Color.Black),
                        contentDescription = null
                    )
                }

                Text(
                    text = "Shredding",
                    fontFamily = Poppins,
                    fontSize = 24.sp
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(20.dp),
            ) {
                Text(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .background(
                            color = Color(0xFFF8F7F7),
                            shape = RoundedCornerShape(20.dp)
                        )
                        .padding(start = 20.dp, end = 20.dp, top = 5.dp, bottom = 5.dp),
                    text = algorithmType.value,
                    fontFamily = Poppins,
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp,
                    color = TextColorOnBackground
                )

                Spacer(
                    modifier = Modifier.padding(top = 20.dp)
                )


                Box(
                    modifier = Modifier
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(150.dp),
                        progress = { shredderAnimatedProgress },
                        color = GreenColor,
                        strokeWidth = 10.dp,
                        strokeCap = StrokeCap.Round,
                        trackColor = OnBackgroundContainer
                    )

                    Text(
                        text = "$shredderProgress%",
                        fontFamily = Poppins,
                        fontSize = 40.sp,
                        fontWeight = FontWeight.Normal,
                        color = GreenColor
                    )
                }
            }

            AppElevatedButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .padding(20.dp),
                onClick = { showBackPrompt = true },
                text = "Stop Shred",
                containerColor = GreenColor,
            )
        }

    }
}