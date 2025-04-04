package com.android.bitshredder.ui.components

import android.content.Context
import android.text.format.Formatter
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.bitshredder.models.DeviceStorageInfo
import com.android.bitshredder.ui.buttons.AppElevatedButton
import com.android.bitshredder.ui.theme.GreenColor
import com.android.bitshredder.ui.theme.OnBackgroundContainer
import com.android.bitshredder.ui.theme.Poppins
import com.android.bitshredder.ui.theme.TextColorOnBackground

@Composable
@Preview
fun FreeSpaceComponent(
    modifier: Modifier = Modifier,
    storageInfo: DeviceStorageInfo = DeviceStorageInfo(),
    onShredFreeSpaceClicked: (() -> Unit)? = null,
    onRefresh: (() -> Unit)? = null
) {
    val context: Context = LocalContext.current

    val formattedFreeSpace by remember {
        mutableStateOf(
            Formatter.formatFileSize(
                context.applicationContext,
                storageInfo.freeSpace
            )
        )
    }
    val formattedTotalSpace by remember {
        mutableStateOf(
            Formatter.formatFileSize(
                context.applicationContext,
                storageInfo.totalSpace
            )
        )
    }
    val freeSpaceProgress by animateFloatAsState(
        targetValue = storageInfo.freeSpace.toFloat() / storageInfo.totalSpace.toFloat()
    )


    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(color = OnBackgroundContainer, shape = RoundedCornerShape(20.dp))
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.size(60.dp),
                    strokeCap = StrokeCap.Round,
                    strokeWidth = 8.dp,
                    progress = { freeSpaceProgress },
                    color = GreenColor,
                    trackColor = Color(0xFFE7E7E7)
                )

                IconButton(
                    onClick = { onRefresh?.invoke() }, colors = IconButtonDefaults.iconButtonColors(
                        contentColor = TextColorOnBackground
                    )
                ) {
                    Icon(
                        imageVector = Icons.Filled.Refresh, contentDescription = null
                    )
                }
            }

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

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = formattedFreeSpace,
                        color = GreenColor,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 22.sp,
                        fontFamily = Poppins
                    )

                    Text(
                        text = " / $formattedTotalSpace",
                        color = Color.Gray,
                        fontWeight = FontWeight.Normal,
                        fontSize = 12.sp,
                        fontFamily = Poppins
                    )
                }
            }
        }

        AppElevatedButton(
            text = "Shred Free Space",
            onClick = onShredFreeSpaceClicked,
            containerColor = GreenColor,
            contentColor = Color.White
        )
    }
}