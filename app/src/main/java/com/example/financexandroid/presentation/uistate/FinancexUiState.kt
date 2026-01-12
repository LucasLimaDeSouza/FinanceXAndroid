package com.example.financexandroid.presentation.uistate

import com.example.financexandroid.presentation.data.local.model.InvoiceRoomModel

sealed class FinancexUiState {
    object Loading: FinancexUiState()
    data class Success(val invoice: InvoiceRoomModel): FinancexUiState()
    data class Error(val msg: String): FinancexUiState()
}