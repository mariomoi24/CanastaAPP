package com.example.canastaapp

import com.example.canastaapp.auth.presentation.AuthViewModel
import com.example.canastaapp.core.data.database.AppDatabase
import com.example.canastaapp.core.data.database.DatabaseModule
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

object KoinAppModule {
    val viewModels = module {
        singleOf(::AuthViewModel)
    }
    val database = module {
        singleOf(::DatabaseModule)
    }


}