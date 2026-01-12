package com.example.financexandroid.presentation.components.CardSlot

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.financexandroid.presentation.components.modals.BottomSheet
import com.example.financexandroid.presentation.data.local.model.InvoiceModel
import com.example.financexandroid.presentation.viewmodel.FinancexViewModel
import com.example.financexandroid.ui.theme.Green60
import com.example.financexandroid.ui.theme.RedButton
import com.example.financexandroid.ui.theme.White100
import org.koin.androidx.compose.koinViewModel


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CardExpensesSlot(invoiceModel: InvoiceModel) {

    var showBottomSheet by remember { mutableStateOf(false) }

    if (showBottomSheet) {
        BottomSheet(
            onDismiss = { showBottomSheet = false },
            invoiceModel = invoiceModel,
            editOrNo = true
        )
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(150.dp)
            .clip(RoundedCornerShape(5.dp))
            .background(White100)
            .padding(20.dp)
            .clickable(
                onClick = {
                    showBottomSheet = true
                }
            )
    ) {
        Column {

            Column{
                val incomeOrOutcome = if (invoiceModel.income_or_outcome == 1) "" else "-"
                val colorValue = if (invoiceModel.income_or_outcome == 1) Green60 else RedButton
                Text(invoiceModel.description, modifier = Modifier.padding(5.dp), fontWeight = FontWeight.Medium)
                Text(
                    "$incomeOrOutcome R$: ${invoiceModel.value}",
                    color = colorValue,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    invoiceModel.other_information,
                    modifier = Modifier.fillMaxSize(),
                    color = colorValue,
                    lineHeight = 16.sp,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                val incomeOrOutcome = if (invoiceModel.income_or_outcome == 1) "Entrada" else "Saída"
                Text(incomeOrOutcome, fontWeight = FontWeight.Medium)
                Text(invoiceModel.date, fontWeight = FontWeight.Medium)
            }
        }
    }
}
