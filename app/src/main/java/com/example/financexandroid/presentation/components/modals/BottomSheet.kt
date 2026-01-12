package com.example.financexandroid.presentation.components.modals

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.financexandroid.R
import com.example.financexandroid.presentation.components.ButtonSlot.ButtonSlot
import com.example.financexandroid.presentation.components.InputSlot.InputSlot
import com.example.financexandroid.presentation.data.local.model.InvoiceModel
import com.example.financexandroid.presentation.viewmodel.FinancexViewModel
import com.example.financexandroid.ui.theme.Black80
import com.example.financexandroid.ui.theme.GreenButton
import com.example.financexandroid.ui.theme.Purple40
import com.example.financexandroid.ui.theme.Purple60
import com.example.financexandroid.ui.theme.Red60
import com.example.financexandroid.ui.theme.RedButton
import com.example.financexandroid.ui.theme.White80
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter


//@Preview
//@Composable
//fun BottomSheetPreview() {
//    BottomSheet()
//}

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomSheet(
    onDismiss: () -> Unit,
    viewmodel: FinancexViewModel = koinViewModel<FinancexViewModel>(),
    editOrNo: Boolean = false,
    invoiceModel: InvoiceModel = InvoiceModel(
        id = 0,
        description = "",
        value = 0,
        income_or_outcome = 1,
        other_information = "",
        date = "",
        date_positive_state = "",
        date_negative_state = ""
    )
) {
    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()
    var showDatePicker by remember { mutableStateOf(false) }
    var showErroMessage by remember { mutableStateOf(false) }
    var selectedDate by remember { mutableStateOf(LocalDate.now()) }
//    val datePickerState = rememberDatePickerState(
//        initialSelectedDateMillis = selectedDate.atStartOfDay(ZoneId.systemDefault()).toInstant()
//            .toEpochMilli()
//    )

    val description by viewmodel.descriptionState.collectAsState()
    val value by viewmodel.valueState.collectAsState()
    val incomeOrOutcome by viewmodel.incomeOrOutcomeState.collectAsState()
    val other_information by viewmodel.other_informationState.collectAsState()
    val date by viewmodel.dateState.collectAsState()
    val insertState by viewmodel.insertState.collectAsState()

    var nameNewValue by remember { mutableStateOf(invoiceModel.description) }
    var priceNewValue by remember { mutableIntStateOf(invoiceModel.value) }
    var incomeOrOutcomeNewValue by remember { mutableIntStateOf(invoiceModel.income_or_outcome) }
    var categoryNewValue by remember { mutableStateOf(invoiceModel.other_information) }
    var dateNewValue by remember { mutableStateOf(invoiceModel.date) }

    fun insertOrUpdate() {
        scope.launch {

            when (editOrNo) {
                true -> {
                    if (nameNewValue.isBlank() || categoryNewValue.isBlank()) {
                        showErroMessage = true
                    } else {

                        viewmodel.updateInvoice(
                            InvoiceModel(
                                id = invoiceModel.id,
                                description = nameNewValue,
                                value = priceNewValue.toInt(),
                                income_or_outcome = incomeOrOutcomeNewValue,
                                other_information = categoryNewValue,
                                date = dateNewValue.format(
                                    DateTimeFormatter.ofPattern("dd/MM/yyyy")
                                ),
                                date_positive_state = "",
                                date_negative_state = ""
                            )
                        )
                        onDismiss()
                    }
                }

                else -> {
                    if (description.isBlank() || value.isBlank()) {
                        showErroMessage = true
                    } else {
                        viewmodel.insertInvoice()
                        onDismiss()
                    }
                }
            }
        }
    }

    ModalBottomSheet(
        onDismissRequest = {
            onDismiss()
        },
        sheetState = sheetState
    ) {

        Column(
            modifier = Modifier
                .padding(25.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "Cadastrar Transação",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = Purple40
                )
                ButtonSlot(
                    text = {
                        Icon(
                            contentDescription = "entrada",
                            imageVector = ImageVector.vectorResource(R.drawable.down_24),
                            tint = Color.Unspecified,
                            modifier = Modifier.size(35.dp)
                        )
                    },
                    onClick = {
                        onDismiss()
                    },
                    modifier = Modifier
                        .padding(2.dp),
                    backgroundColor = Color.Transparent
                )
            }
            when (showErroMessage) {
                true -> {
                    Text(
                        "Descrição e Valor são obrigatórios",
                        color = Red60,
                        fontWeight = FontWeight.Bold
                    )
                }

                else -> {
                    Text("")
                }
            }
            InputSlot(
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Descrição") },
                value = if (editOrNo) nameNewValue else description,
                onChange = { if (editOrNo) nameNewValue = it else viewmodel.insertName(it) },
                keyboardType = KeyboardType.Text

            )
            InputSlot(
                modifier = Modifier
                    .fillMaxWidth(),
                label = {
                    Text(
                        "Valor"
                    )
                },
                value = if (editOrNo) priceNewValue.toString() else value,
                onChange = {
                    if (editOrNo) priceNewValue = it.toInt() else viewmodel.insertPrice(it)
                },
                keyboardType = KeyboardType.Number

            )
            Spacer(modifier = Modifier.height(15.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                ButtonSlot(
                    text = {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Icon(
                                contentDescription = "entrada",
                                imageVector = ImageVector.vectorResource(R.drawable.entradas),
                                tint = Color.Unspecified,
                                modifier = Modifier.size(35.dp)
                            )
                            Text("Entrada", color = Black80)
                        }
                    },
                    onClick = {
                        if (editOrNo) incomeOrOutcomeNewValue =
                            1 else viewmodel.insertIncomeOrOutcome(true)
                    },
                    modifier = Modifier
                        .width(160.dp)
                        .height(70.dp),
                    backgroundColor = if (editOrNo) {
                        if (incomeOrOutcomeNewValue == 1) {
                            GreenButton
                        } else {
                            White80
                        }
                    } else {
                        if (incomeOrOutcome) {
                            GreenButton
                        } else {
                            White80
                        }
                    }


                )
                ButtonSlot(

                    text = {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Icon(
                                contentDescription = "saída",
                                imageVector = ImageVector.vectorResource(R.drawable.sa_das),
                                tint = Color.Unspecified,
                                modifier = Modifier.size(35.dp)
                            )
                            Text("Saída", color = Black80)
                        }
                    },
                    onClick = {
                        if (editOrNo) incomeOrOutcomeNewValue =
                            0 else viewmodel.insertIncomeOrOutcome(false)
                    },
                    modifier = Modifier
                        .width(160.dp)
                        .height(70.dp),
                    backgroundColor = if (editOrNo) {
                        if (incomeOrOutcomeNewValue == 0) {
                            RedButton
                        } else {
                            White80
                        }
                    } else {
                        if (!incomeOrOutcome) {
                            RedButton
                        } else {
                            White80
                        }
                    }

                )
            }
            Spacer(modifier = Modifier.height(15.dp))
            InputSlot(
                modifier = Modifier
                    .fillMaxWidth(),
                label = {
                    Text(
                        "Informações Adcionais"
                    )
                },
                value = if (editOrNo) categoryNewValue else other_information,
                onChange = {
                    if (editOrNo) categoryNewValue = it else viewmodel.insertCategory(it)
                },
                keyboardType = KeyboardType.Text

            )
            Spacer(modifier = Modifier.height(15.dp))
            InputSlot(
                modifier = Modifier
                    .fillMaxWidth(),
                label = {
                    Text(
                        "Data"
                    )
                },
                value = if (editOrNo) dateNewValue else selectedDate.format(
                    DateTimeFormatter.ofPattern(
                        "dd/MM/yyyy"
                    )
                ),
                onChange = {},
                readOnly = true,
                interactionSource = remember {
                    MutableInteractionSource()
                }.also {
                    LaunchedEffect(it) {
                        it.interactions.collectLatest { interaction ->
                            if (interaction is PressInteraction.Release) {
                                showDatePicker = true
                            }
                        }
                    }
                },
                keyboardType = KeyboardType.Text

            )
            Spacer(modifier = Modifier.height(15.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                ButtonSlot(
                    text = {
                        Text(
                            "Salvar", fontSize = 25.sp,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    onClick = { insertOrUpdate() },
                    modifier = Modifier
                        .weight(1f)
                        .height(80.dp),
                    backgroundColor = Purple60
                )
                ButtonSlot(
                    text = {
                        Text(
                            "Excluir", fontSize = 25.sp,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    onClick = { viewmodel.deleteInvoice(invoiceModel) },
                    modifier = Modifier
                        .weight(1f)
                        .height(80.dp),
                    backgroundColor = Red60
                )
            }
            if (showDatePicker) {

                val datePickerState = rememberDatePickerState(
                    initialSelectedDateMillis = selectedDate
                        .atStartOfDay(ZoneId.systemDefault())
                        .toInstant()
                        .toEpochMilli()
                )

                DatePickerDialog( // ENTENDER MELHOR PARA RESOLVER A DATA INICIAL 
                    onDismissRequest = { showDatePicker = false },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                datePickerState.selectedDateMillis?.let { millis ->

                                    selectedDate = Instant.ofEpochMilli(millis)
                                        .atZone(ZoneId.systemDefault())
                                        .toLocalDate()
                                    if (editOrNo) {
                                        dateNewValue =
                                            selectedDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                                    } else {
                                        viewmodel.insertDate(selectedDate)
                                    }


                                }
                                showDatePicker = false
                            }
                        ) { Text("OK") }
                    },
                    dismissButton = {
                        TextButton(onClick = { showDatePicker = false }) {
                            Text("Cancelar")
                        }
                    }
                )
                {
                    DatePicker(
                        state = datePickerState,
                    )
                }
            }
        }

    }


}
