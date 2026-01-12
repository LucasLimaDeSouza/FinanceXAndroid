package com.example.financexandroid.presentation.data.local.model

data class InvoiceModel (
    val id: Int = 0,
    val description: String,
    val value: Int,
    val income_or_outcome: Int,
    val other_information: String,
    val date: String,
    val date_positive_state: String = "",
    val date_negative_state: String = ""
)