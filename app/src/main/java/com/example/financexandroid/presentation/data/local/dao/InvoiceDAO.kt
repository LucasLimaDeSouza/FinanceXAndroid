package com.example.financexandroid.presentation.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.financexandroid.presentation.data.local.model.InvoiceModel
import com.example.financexandroid.presentation.data.local.model.InvoiceRoomModel
import kotlinx.coroutines.flow.Flow

@Dao
interface InvoiceDAO {

    @Transaction
    @Query("SELECT * FROM invoice")
    fun getAllInvoices(): Flow<List<InvoiceModel>>

    @Insert
    suspend fun insertInvoice(invoiceRoomModel: InvoiceRoomModel): Long

    @Update
    suspend fun updateInvoice(invoiceRoomModel: InvoiceRoomModel)

    @Delete
    suspend fun deleteInvoice(invoiceRoomModel: InvoiceRoomModel)
}