package com.example.financexandroid.presentation.screens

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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.financexandroid.R
import com.example.financexandroid.presentation.components.ButtonSlot.ButtonSlot
import com.example.financexandroid.presentation.components.CardSlot.CardExpensesSlot
import com.example.financexandroid.presentation.components.CardSlot.CardSlotRowList
import com.example.financexandroid.presentation.components.FigureComponent
import com.example.financexandroid.presentation.components.modals.BottomSheet
import com.example.financexandroid.presentation.uistate.UiState
import com.example.financexandroid.presentation.viewmodel.FinancexViewModel
import com.example.financexandroid.ui.theme.Green60
import com.example.financexandroid.ui.theme.Purple40
import com.example.financexandroid.ui.theme.Purple60
import com.example.financexandroid.ui.theme.PurpleGrey40
import com.example.financexandroid.ui.theme.Red60
import com.example.financexandroid.ui.theme.White100
import org.koin.androidx.compose.koinViewModel


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun FinancexScreen(
    viewModel: FinancexViewModel = koinViewModel<FinancexViewModel>()
) {

    var showBottomSheet by remember { mutableStateOf(false) }
    var showText by remember { mutableStateOf(true) }
    val state by viewModel.invoices.collectAsState()
    val datePositiveState by viewModel.datePositiveState.collectAsState()
    val dateNegativeState by viewModel.dateNegativeState.collectAsState()
    val total by viewModel.totalValueState.collectAsState()
    val income by viewModel.totalIncomeState.collectAsState()
    val outcome by viewModel.totalOutcomeState.collectAsState()

    if (showBottomSheet) {
        BottomSheet(
            onDismiss = { showBottomSheet = false }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .background(Purple40)
                .fillMaxWidth()
                .height(234.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .padding(0.dp, 35.dp, 0.dp, 0.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Text(
                    text = "FinanceX",
                    color = White100
                )
                ButtonSlot(
                    backgroundColor = Purple60,
                    modifier = Modifier
                        .width(150.dp)
                        .height(60.dp),

                    text = {
                        Text(
                            modifier = Modifier
                                .fillMaxWidth(),
                            text = "Nova Transação",
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center,
                        )
                    },

                    onClick = { showBottomSheet = true }
                )
            }
        }

        Spacer(modifier = Modifier.height(65.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()

        ) {
            Spacer(modifier = Modifier.width(6.dp))
            if (showText) {
                Text(
                    text = "Listagem",
                    color = Purple40,
                    fontSize = 25.sp
                )
            } else {
                Text(
                    text = "",
                    color = Purple40,
                    fontSize = 25.sp
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
//            verticalArrangement = Arrangement.Center
        ) {


            //WHEN PARA GERENCIAMENTO DE STATE

            when (state) {

                is UiState.Loading -> {
                    CircularProgressIndicator()
                }

                is UiState.Success -> {
                    val invoice = (state as UiState.Success).data

                    if (invoice.isEmpty()) {
                        FigureComponent()
                        showText = false
                    } else {

                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .weight(1f),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            items(
                                items = invoice,
                                key = { it.id }
                            ) { invoiceModel ->
                                CardExpensesSlot(invoiceModel = invoiceModel)
                                Spacer(modifier = Modifier.height(5.dp))
                            }
                        }
                    }

                }

                is UiState.Error -> {
                    val error = (state as UiState.Error).msg
                    Text(
                        text = error,
                        color = Purple40,
                        fontSize = 25.sp
                    )
                    CircularProgressIndicator()

                }


//                is UiState.Success<*> ->
            }


        }
    }
    LazyRow(
        modifier = Modifier
            .offset(y = (127).dp)
    ) {
        item {
            CardSlotRowList(
                title = "Total",
                value = total,
                imageVector = ImageVector.vectorResource(R.drawable.total),
                description = if (total == 0) {
                    "Saldo Zerado"
                } else if (total <= 0) {
                    "Saldo Negativo"
                } else {
                    "Saldo Positivo"
                },
                background = if (total == 0) {
                    PurpleGrey40
                } else if (total <= 0) {
                    Red60
                } else {
                    Green60
                },
                fontColor = White100,
                totalOrNO = true
            )
            Spacer(modifier = Modifier.width(15.dp))
            CardSlotRowList(
                title = "Entrada",
                value = income,
                imageVector = ImageVector.vectorResource(R.drawable.entradas),
                description = "Ultima entrada",
                dateState = datePositiveState,
                totalOrNO = false
            )
            Spacer(modifier = Modifier.width(15.dp))
            CardSlotRowList(
                title = "Saida",
                value = outcome,
                imageVector = ImageVector.vectorResource(R.drawable.sa_das),
                description = "Ultima saída",
                dateState = dateNegativeState,
                totalOrNO = false
            )
            Spacer(modifier = Modifier.width(15.dp))
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
fun FinancexScreenPreview() {
    FinancexScreen()
}