package com.example.financexandroid.presentation.components.ButtonSlot

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ButtonSlot(
    text: @Composable () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier,
    backgroundColor: Color
) {
    Button(
        shape = RoundedCornerShape(5.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor
        ),
        modifier = modifier,
        onClick = onClick
    ) {
        text()
    }
}