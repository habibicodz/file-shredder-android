package com.android.bitshredder.screens.main

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.bitshredder.R
import com.android.bitshredder.ui.theme.BackgroundColor
import com.android.bitshredder.ui.theme.OnBackgroundContainer
import com.android.bitshredder.ui.theme.Poppins

@Composable
@Preview
fun SettingsScreen(
    onBackClicked: (() -> Unit)? = null
) {
    BackHandler {
        onBackClicked?.invoke()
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
                    text = "Settings",
                    fontFamily = Poppins,
                    fontSize = 24.sp
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = OnBackgroundContainer,
                            shape = RoundedCornerShape(20.dp)
                        )
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically)
                ) {
                    Text(
                        "Made with \u2764\uFE0F by habibicodz",
                        fontFamily = Poppins,
                        textAlign = TextAlign.Center,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Normal
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(
                            10.dp,
                            Alignment.CenterHorizontally
                        )
                    ) {
                        SocialView(
                            painter = painterResource(R.drawable.twitter)
                        )
                        SocialView(
                            painter = painterResource(R.drawable.github)
                        )
                        SocialView(
                            painter = painterResource(R.drawable.linkedin)
                        )
                    }
                }
            }
        }
    }
}

@Composable
@Preview
fun SocialView(
    modifier: Modifier = Modifier,
    painter: Painter = painterResource(R.drawable.twitter),
    onClick: (() -> Unit)? = null
) {
    Image(
        modifier = Modifier
            .clip(shape = RoundedCornerShape(10 .dp))
            .size(50.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(),
                enabled = true,
                onClick = {
                    onClick?.invoke()
                }
            ),
        painter = painter,
        contentDescription = "Social Icon"
    )
}