package com.android.bitshredder.ui.buttons

import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.bitshredder.ui.theme.GreenColor
import com.android.bitshredder.ui.theme.Poppins
import com.android.bitshredder.ui.theme.PrimaryColor
import com.android.bitshredder.ui.theme.PrimaryColorLight

@Composable
@Preview
fun AppElevatedButton(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    text: String = "Button",
    containerColor: Color = GreenColor,
    contentColor: Color = Color.White,
    fontSize: TextUnit = 16.sp
) {
    Button(
        modifier = modifier,
        onClick = { onClick?.invoke() },
        colors = ButtonDefaults.elevatedButtonColors(
            containerColor = containerColor,
            contentColor = contentColor
        )
    ) {
        Text(text = text, fontWeight = FontWeight.Normal, fontSize = fontSize, fontFamily = Poppins)
    }
}