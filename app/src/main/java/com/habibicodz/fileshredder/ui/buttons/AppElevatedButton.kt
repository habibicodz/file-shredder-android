package com.habibicodz.fileshredder.ui.buttons

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.habibicodz.fileshredder.ui.theme.PrimaryColor
import com.habibicodz.fileshredder.ui.theme.PrimaryColorLight

@Composable
@Preview
fun AppElevatedButton (
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    text: String = "Button",
    containerColor: Color = PrimaryColorLight,
    contentColor: Color = PrimaryColor
    ) {
    Button(
        modifier = modifier,
        onClick = { onClick?.invoke() },
        colors = ButtonDefaults.elevatedButtonColors(
            containerColor = containerColor,
            contentColor = contentColor
        )
    ) {
        Text(text = text, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
    }
}