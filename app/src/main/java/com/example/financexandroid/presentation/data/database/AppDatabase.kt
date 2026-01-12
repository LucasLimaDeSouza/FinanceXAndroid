package com.example.financexandroid.presentation.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.financexandroid.presentation.data.local.dao.InvoiceDAO
import com.example.financexandroid.presentation.data.local.model.InvoiceRoomModel


@Database(entities = [InvoiceRoomModel::class], version = 7) // (version++) SEMPRE QUE ALTERAR A TABELA
abstract class AppDatabase: RoomDatabase() {
    abstract fun invoiceDAO(): InvoiceDAO

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "invoice"
                )
                    .fallbackToDestructiveMigration() // SEMPRE QUE ALTERAR A TABELA
                    .build()
            }
        }
    }
}