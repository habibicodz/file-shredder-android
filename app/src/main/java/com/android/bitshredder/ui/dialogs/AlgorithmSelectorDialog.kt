package com.android.bitshredder.ui.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.android.bitshredder.shredder.ShredAlgorithm
import com.android.bitshredder.ui.buttons.AppElevatedButton
import com.android.bitshredder.ui.theme.BackgroundColor
import com.android.bitshredder.ui.theme.GreenColor
import com.android.bitshredder.ui.theme.OnBackgroundContainer
import com.android.bitshredder.ui.theme.Poppins
import com.android.bitshredder.ui.theme.TextColorOnBackground

@Composable
@Preview
fun AlgorithmSelectorDialog(
    onDismissRequest: (() -> Unit)? = null,
    onAlgorithmSelect: ((ShredAlgorithm) -> Unit)? = null
) {
    var selectedMethod by remember {
        mutableStateOf<ShredAlgorithm?>(null)
    }

    Dialog(
        onDismissRequest = {
            onDismissRequest?.invoke()
        },
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = BackgroundColor,
                    shape = RoundedCornerShape(20.dp),
                )
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "All Methods",
                fontFamily = Poppins,
                fontWeight = FontWeight.Normal,
                fontSize = 20.sp,
                color = TextColorOnBackground,
                textAlign = TextAlign.Center
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape = RoundedCornerShape(20.dp))
                    .background(
                        color = OnBackgroundContainer
                    )
            ) {
                items(ShredAlgorithm.entries.count(), key = { index -> index }) { index ->
                    val algo = ShredAlgorithm.entries[index]
                    val algoName = algo.algoName
                    val isSelected = algo == selectedMethod

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(
                                interactionSource = remember {
                                    MutableInteractionSource()
                                },
                                indication = ripple(),
                                enabled = true,
                                onClick = {
                                    selectedMethod = algo
                                }
                            )
                            .padding(15.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = algoName,
                            fontFamily = Poppins,
                            fontWeight = FontWeight.Normal,
                            fontSize = 16.sp
                        )
                        Spacer(
                            modifier = Modifier.weight(1f)
                        )
                        RadioButton(
                            modifier = Modifier.size(20.dp),
                            selected = isSelected, onClick = {
                                selectedMethod = algo
                            }, colors = RadioButtonDefaults.colors(
                                selectedColor = GreenColor
                            )
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp, alignment = Alignment.End)
            ) {
                AppElevatedButton(
                    text = "Cancel",
                    containerColor = OnBackgroundContainer,
                    contentColor = TextColorOnBackground,
                    onClick = onDismissRequest
                )

                AppElevatedButton(
                    text = "Select",
                    onClick = {
                        selectedMethod?.let {
                            onAlgorithmSelect?.invoke(it)
                        }
                    },
                    containerColor = GreenColor
                )
            }
        }
    }
}