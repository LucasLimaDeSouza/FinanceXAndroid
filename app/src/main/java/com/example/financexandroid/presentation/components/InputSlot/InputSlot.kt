package com.example.financexandroid.presentation.components.InputSlot

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType

@Composable
fun InputSlot(
    modifier: Modifier,
    label: @Composable () -> Unit,
    readOnly: Boolean = false,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    value: String,
    onChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        label = { label() },
        modifier = modifier,
        value = value,
        readOnly = readOnly,
        onValueChange = onChange,
        interactionSource = interactionSource,
        keyboardOptions = KeyboardOptions.Default.copy(
            keyboardType = keyboardType
        ),
    )
}