package com.android.bitshredder.screens.app

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.bitshredder.R
import com.android.bitshredder.ui.theme.BackgroundColor
import com.android.bitshredder.ui.theme.Poppins
import com.android.bitshredder.ui.theme.PrimaryColor

@Composable
@Preview
fun SplashScreen() {
    val context: Context = LocalContext.current
    val appName = remember {
        context.applicationContext.getString(R.string.app_name)
    }

    Scaffold(
        containerColor = BackgroundColor
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        )
    }

//    Scaffold(
//        containerColor = Color.White
//    ) { innerPadding ->
//        Box(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(innerPadding)
//        ) {
//            Column(
//                modifier = Modifier.align(Alignment.Center),
//                verticalArrangement = Arrangement.spacedBy(20.dp),
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//                Image(
//                    modifier = Modifier
//                        .size(80.dp),
//                    imageVector = Icons.Filled.Delete,
//                    colorFilter = ColorFilter.tint(color = PrimaryColor),
//                    contentDescription = null
//                )
//
//                Text(
//                    text = appName,
//                    fontFamily = Poppins,
//                    fontSize = 24.sp,
//                    fontWeight = FontWeight.Normal
//                )
//            }
//        }
//    }
}