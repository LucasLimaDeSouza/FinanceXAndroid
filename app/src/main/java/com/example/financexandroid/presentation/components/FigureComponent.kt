package com.example.financexandroid.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.financexandroid.R
import com.example.financexandroid.ui.theme.Purple40

@Preview(showBackground = true)
@Composable
fun FigureComponentPreview(){
    FigureComponent()
}

@Composable
fun FigureComponent(){
    Box(
       contentAlignment = Alignment.Center
    ){
        Column(
            modifier = Modifier
                .width(200.dp)
                .height(200.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.logo),
                contentDescription = "logo_financex",
                modifier = Modifier
                    .width(100.dp)
                    .height(100.dp),
                tint = Color.Unspecified

            )
            Text(
                text = "Registre suas Transações",
                textAlign = TextAlign.Center,
                fontSize = 26.sp,
                fontWeight = FontWeight.Medium,
                color = Purple40
            )
        }
    }
}