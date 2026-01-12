package com.example.financexandroid.presentation.components.CardSlot

import android.os.Build
import androidx.annotation.RequiresApi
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.financexandroid.ui.theme.Black80
import com.example.financexandroid.ui.theme.White100

//@Preview
//@Composable
//fun CardSlotPreview() {
//    CardSlot(
//        title = TODO(),
//        value = TODO(),
//        description = TODO()
//    )
//}


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CardSlotRowList(
    title: String,
    value: Int,
    description: String,
    dateState: String? = null,
    imageVector: ImageVector,
    background: Color = White100,
    fontColor: Color = Black80,
    totalOrNO: Boolean = false
) {
    Box(
        modifier = Modifier
            .width(250.dp)
            .height(150.dp)
            .clip(RoundedCornerShape(5.dp))
            .background(background)
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = title,
                    color = fontColor
                )
                Icon(
                    imageVector = imageVector,
                    contentDescription = "logo_financex",
                    tint = Color.Unspecified

                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = "R$: $value",
                    fontWeight = FontWeight.Bold,
                    color = fontColor
                )
                Spacer(modifier = Modifier.height(5.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = description,
                        color = fontColor
                    )

                    when (totalOrNO) {
                        true -> {
                            Text(
                                text = ""
                            )
                        }

                        false -> {
                            Text(
                                text = dateState.toString(),
                                color = fontColor
                            )
                        }
                    }
                }
            }
        }
    }
}
