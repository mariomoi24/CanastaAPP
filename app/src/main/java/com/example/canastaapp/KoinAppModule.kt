package com.example.canastaapp

import com.example.canastaapp.auth.presentation.AuthViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

object KoinAppModule {
    val viewModels = module {
        singleOf(::AuthViewModel)
    }

}