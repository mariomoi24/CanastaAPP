package com.example.canastaapp.core.presentation

import androidx.compose.runtime.Immutable

@Immutable
data class NavHostState(
    val errorMessages: List<String> = emptyList()
)
