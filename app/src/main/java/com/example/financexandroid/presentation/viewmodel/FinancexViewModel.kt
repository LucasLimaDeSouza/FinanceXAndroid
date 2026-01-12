package com.example.financexandroid.presentation.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.financexandroid.presentation.data.local.model.InvoiceModel
import com.example.financexandroid.presentation.data.local.model.InvoiceRoomModel
import com.example.financexandroid.presentation.data.local.repository.InvoiceRepository
import com.example.financexandroid.presentation.uistate.UiState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class FinancexViewModel(
    private val repository: InvoiceRepository
) : ViewModel() {

    private val _totalValueState = MutableStateFlow(0)
    val totalValueState: StateFlow<Int> = _totalValueState.asStateFlow()

    private val _totalIncomeState = MutableStateFlow(0)
    val totalIncomeState: StateFlow<Int> = _totalIncomeState.asStateFlow()

    private val _totalOutcomeState = MutableStateFlow(0)
    val totalOutcomeState: StateFlow<Int> = _totalOutcomeState.asStateFlow()

    private val _descriptionState = MutableStateFlow("")
    val descriptionState: StateFlow<String> = _descriptionState.asStateFlow()

    private val _valueState = MutableStateFlow("")
    val valueState: StateFlow<String> = _valueState.asStateFlow()

    private val _incomeOrOutcomeState = MutableStateFlow(true)
    val incomeOrOutcomeState: StateFlow<Boolean> = _incomeOrOutcomeState.asStateFlow()

    private val _other_informationState = MutableStateFlow("")
    val other_informationState: StateFlow<String> = _other_informationState.asStateFlow()

    private val _dateState = MutableStateFlow<String>("")
    val dateState: StateFlow<String> = _dateState.asStateFlow()

    private val _datePositiveState = MutableStateFlow<String>("")
    val datePositiveState: StateFlow<String> = _datePositiveState.asStateFlow()

    private val _dateNegativeState = MutableStateFlow<String>("")
    val dateNegativeState: StateFlow<String> = _dateNegativeState.asStateFlow()

    private val _insertState = MutableStateFlow<InsertState>(InsertState.Idle)
    val insertState: StateFlow<InsertState> = _insertState.asStateFlow()

    private val _invoices = MutableStateFlow<UiState<List<InvoiceModel>>>(UiState.Loading)
    val invoices: StateFlow<UiState<List<InvoiceModel>>> = _invoices


    init {
        getAllInvoices()
    }

    fun getAllInvoices() {
        viewModelScope.launch {
            _invoices.value = UiState.Loading
            try {
                val flow = repository.getAllInvoices()

                flow.catch { error ->
                    _invoices.value = UiState.Error("Erro: ${error.message}")
                }.collect { invoices ->
                    _invoices.value = UiState.Success(invoices)

                    val invoiceWithIncome = invoices.filter { it.income_or_outcome == 1 }
                    val invoiceWithOutcome = invoices.filter { it.income_or_outcome == 0 }

                    _totalIncomeState.value = invoiceWithIncome.sumOf { it.value }
                    _totalOutcomeState.value = invoiceWithOutcome.sumOf { it.value }
                    _totalValueState.value = _totalIncomeState.value - _totalOutcomeState.value

                    _datePositiveState.value = invoiceWithIncome.lastOrNull {
                        it.date.isNotBlank()
                    }?.date ?: "--/--/----"

                    _dateNegativeState.value = invoiceWithOutcome.lastOrNull {
                        it.date.isNotBlank()
                    }?.date ?: "--/--/----"

                }
            } catch (e: Exception) {
                _invoices.value = UiState.Error("Erro ao buscar lista: ${e.message}")
            }
        }
    }

    fun insertName(name: String) {
        _descriptionState.value = name
    }

    fun insertPrice(price: String) {
        _valueState.value = price.filter { it.isDigit() }
    }

    fun insertIncomeOrOutcome(insertOrOutcomeIncome: Boolean) {
        _incomeOrOutcomeState.value = insertOrOutcomeIncome
    }

    fun insertCategory(category: String) {
        _other_informationState.value = category
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun insertDate(localDate: LocalDate) {
        _dateState.value = localDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun insertInvoice() {
        viewModelScope.launch {

            _insertState.value = InsertState.Loading

            when (incomeOrOutcomeState.value) {
                true -> _datePositiveState.value = dateState.value
                false -> _dateNegativeState.value = dateState.value
            }

            try {
                val invoice = InvoiceRoomModel(
                    description = descriptionState.value.trim(),
                    value = valueState.value.toInt(),
                    income_or_outcome = incomeOrOutcomeState.value,
                    other_information = other_informationState.value.trim(),
                    date = if (dateState.value.isEmpty()) LocalDate.now()
                        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) else dateState.value,
                    date_positive_state = datePositiveState.value,
                    date_negative_state = dateNegativeState.value
                )
                if (invoice.description.isBlank() || invoice.value == 0 || invoice.date.isBlank()) {
                    _insertState.value = InsertState.Error("Por favor, preencha todos os campos")
                    return@launch
                } else {
                    repository.insertInvoice(invoice)
                    _insertState.value = InsertState.Success
                    clearFields()
                }


            } catch (e: NumberFormatException) {
                _insertState.value = InsertState.Error("Valor do preço inválido")
            } catch (e: Exception) {
                _insertState.value = InsertState.Error("Erro ao inserir: ${e.message}")
            } finally {
                getAllInvoices()
            }


        }
    }

    fun updateInvoice(invoiceModel: InvoiceModel) {
        viewModelScope.launch {

            _insertState.value = InsertState.Loading

            when (invoiceModel.income_or_outcome) {
                1 -> _datePositiveState.update { invoiceModel.date }
                0 -> _dateNegativeState.update { invoiceModel.date }
            }

            try {
                val incomeOrOutcome = invoiceModel.income_or_outcome == 1
                val invoice = InvoiceRoomModel(
                    id = invoiceModel.id,
                    description = invoiceModel.description,
                    value = invoiceModel.value,
                    income_or_outcome = incomeOrOutcome,
                    other_information = invoiceModel.other_information,
                    date = invoiceModel.date.toString(),
                    date_positive_state = datePositiveState.value,
                    date_negative_state = dateNegativeState.value
                )

                repository.updateInvoice(invoice)

            } catch (e: NumberFormatException) {
                _insertState.value = InsertState.Error("Valor do preço inválido")
            } catch (e: Exception) {
                _insertState.value = InsertState.Error("Erro ao inserir: ${e.message}")
            } finally {
                getAllInvoices()
            }
        }
    }

    private fun clearFields() {
        _descriptionState.value = ""
        _valueState.value = ""
        _other_informationState.value = ""
        _incomeOrOutcomeState.value = true
    }

    fun deleteInvoice(invoiceModel: InvoiceModel) {
        viewModelScope.launch {

            val income_or_outcome = invoiceModel.income_or_outcome == 1

            val invoiceRoomModel = InvoiceRoomModel(
                id = invoiceModel.id,
                description = invoiceModel.description,
                value = invoiceModel.value,
                income_or_outcome = income_or_outcome,
                other_information = invoiceModel.other_information,
                date = invoiceModel.date.toString(),
                date_positive_state = datePositiveState.value,
                date_negative_state = dateNegativeState.value
            )

            repository.deletInvoice(invoiceRoomModel)
            getAllInvoices()
        }
    }

}

sealed class InsertState {
    object Idle : InsertState()
    object Loading : InsertState()
    object Success : InsertState()
    data class Error(val message: String) : InsertState()
}

sealed class InvoiceState {
    object Idle : InvoiceState()
    object Loading : InvoiceState()
    data class Success(val invoice: Flow<List<InvoiceModel>>) : InvoiceState()
    data class Error(val msg: String) : InvoiceState()
}