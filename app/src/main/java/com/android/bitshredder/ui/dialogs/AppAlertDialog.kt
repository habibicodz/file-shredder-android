package com.android.bitshredder.ui.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.android.bitshredder.ui.buttons.AppElevatedButton
import com.android.bitshredder.ui.theme.GreenColor
import com.android.bitshredder.ui.theme.OnBackgroundContainer
import com.android.bitshredder.ui.theme.Poppins
import com.android.bitshredder.ui.theme.TextColorOnBackground

@Composable
@Preview
fun AppAlertDialog(
    title: String? = null,
    description: String? = null,
    negativeButtonTitle: String = "Cancel",
    positiveButtonTitle: String = "Confirm",
    onPositiveClicked: (() -> Unit)? = null,
    onNegativeClicked: (() -> Unit)? = null,
    onDismissRequest: (() -> Unit)? = null,
    highlightColor: Color = GreenColor
) {
    Dialog(
        onDismissRequest = {
            onDismissRequest?.invoke()
        },
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(20.dp),
                )
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            title?.let {
                Text(
                    text = title,
                    fontFamily = Poppins,
                    fontWeight = FontWeight.Normal,
                    fontSize = 24.sp,
                    color = TextColorOnBackground,
                    textAlign = TextAlign.Center
                )
            }

            description?.let {
                Text(
                    text = description,
                    fontFamily = Poppins,
                    fontWeight = FontWeight.Normal,
                    fontSize = 14.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp, alignment = Alignment.End)
            ) {
                AppElevatedButton(
                    text = negativeButtonTitle,
                    containerColor = OnBackgroundContainer,
                    contentColor = TextColorOnBackground,
                    onClick = onNegativeClicked
                )

                AppElevatedButton(
                    text = positiveButtonTitle,
                    onClick = onPositiveClicked,
                    containerColor = highlightColor
                )
            }
        }
    }
}