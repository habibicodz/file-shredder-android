package com.habibicodz.fileshredder.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.habibicodz.fileshredder.ui.buttons.AppElevatedButton
import com.habibicodz.fileshredder.ui.theme.GreenColor
import com.habibicodz.fileshredder.ui.theme.GreenColorLight
import com.habibicodz.fileshredder.ui.theme.TextColorOnBackground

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
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Column (
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
        ) {
            Text(
                text = "Free Space",
                color = Color.Gray,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = formatedFreeSpace,
                color = TextColorOnBackground,
                fontWeight = FontWeight.Bold,
                fontSize = 40.sp,
            )
        }

        AppElevatedButton(
            text = "Shred Free Space",
            onClick = onShredFreeSpace,
            containerColor = GreenColorLight,
            contentColor = GreenColor
        )
    }
}