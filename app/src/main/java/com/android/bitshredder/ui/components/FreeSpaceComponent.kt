package com.android.bitshredder.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.bitshredder.ui.buttons.AppElevatedButton
import com.android.bitshredder.ui.theme.GreenColor
import com.android.bitshredder.ui.theme.Poppins
import com.android.bitshredder.ui.theme.TextColorOnBackground

@Composable
@Preview
fun FreeSpaceComponent(
    modifier: Modifier = Modifier,
    freeSpace: Long = 5000L,
    onShredFreeSpace: (() -> Unit)? = null
) {
    val formatedFreeSpace by remember(freeSpace) {
        mutableStateOf("7.5 GB")
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(color = Color(0xFFF6F6F6), shape = RoundedCornerShape(20.dp))
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            CircularProgressIndicator(
                modifier = Modifier.size(60.dp),
                strokeCap = StrokeCap.Round,
                strokeWidth = 8.dp,
                progress = { 0.5f },
                color = GreenColor,
                trackColor = Color(0xFFE7E7E7)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth(),
            ) {
                Text(
                    text = "Free Space",
                    color = Color.Gray,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    fontFamily = Poppins
                )

                Text(
                    text = formatedFreeSpace,
                    color = TextColorOnBackground,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 40.sp,
                    fontFamily = Poppins
                )
            }
        }

        AppElevatedButton(
            text = "Shred Free Space",
            onClick = onShredFreeSpace,
            containerColor = GreenColor,
            contentColor = Color.White
        )
    }
}