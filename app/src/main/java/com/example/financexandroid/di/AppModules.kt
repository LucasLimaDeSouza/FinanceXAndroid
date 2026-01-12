package com.example.financexandroid.di
import com.example.financexandroid.presentation.data.database.AppDatabase
import com.example.financexandroid.presentation.data.local.dao.InvoiceDAO
import com.example.financexandroid.presentation.data.local.repository.InvoiceRepository
import com.example.financexandroid.presentation.viewmodel.FinancexViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

// di/modules/AppModule.kt
val databaseModule = module {
    single<AppDatabase> {
        AppDatabase.getInstance(androidContext())
    }

    single<InvoiceDAO> {
        get<AppDatabase>().invoiceDAO()
    }
}

val repositoryModule = module {
    single<InvoiceRepository> {
        InvoiceRepository(get())
    }
}

val viewModelModule = module {
    viewModelOf(::FinancexViewModel)
}

val appModule = databaseModule + repositoryModule + viewModelModule

//val networkModule = module {
//    single {
//        HttpClient(Android) {
//            install(Logging) {
//                level = LogLevel.ALL
//            }
//            install(ContentNegotiation) {
//                json(Json {
//                    ignoreUnknownKeys = true
//                })
//            }
//            engine { // tratar o erro na UX
//                connectTimeout = 30_000 //min
//                socketTimeout = 30_000 // max
//            }
//        }
//    }
//
//}