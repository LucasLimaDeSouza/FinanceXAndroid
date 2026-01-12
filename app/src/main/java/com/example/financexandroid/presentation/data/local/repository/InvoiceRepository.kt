package com.example.financexandroid.presentation.data.local.repository

import com.example.financexandroid.presentation.data.local.dao.InvoiceDAO
import com.example.financexandroid.presentation.data.local.model.InvoiceModel
import com.example.financexandroid.presentation.data.local.model.InvoiceRoomModel
import kotlinx.coroutines.flow.Flow

class InvoiceRepository(
    val invoiceDAO: InvoiceDAO
) {
    fun getAllInvoices(): Flow<List<InvoiceModel>> {
        return invoiceDAO.getAllInvoices()
    }

    suspend fun insertInvoice(invoice: InvoiceRoomModel): Long {
        return invoiceDAO.insertInvoice(invoice)
    }

    suspend fun deletInvoice(invoiceRoomModel: InvoiceRoomModel) {
        invoiceDAO.deleteInvoice(invoiceRoomModel)
    }

    suspend fun updateInvoice(invoiceRoomModel: InvoiceRoomModel) {
        invoiceDAO.updateInvoice(invoiceRoomModel)
    }
}