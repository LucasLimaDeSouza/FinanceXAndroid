package com.example.financexandroid.presentation.data.local.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "invoice")
data class InvoiceRoomModel (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "description") val description: String,
    @ColumnInfo(name = "value") val value: Int,
    @ColumnInfo(name = "income_or_outcome") val income_or_outcome: Boolean = true,
    @ColumnInfo(name = "other_information") val other_information: String = "",
    @ColumnInfo(name = "date") val date: String,
    @ColumnInfo(name = "date_positive_state") val date_positive_state: String = "",
    @ColumnInfo(name = "date_negative_state") val date_negative_state: String = ""
)