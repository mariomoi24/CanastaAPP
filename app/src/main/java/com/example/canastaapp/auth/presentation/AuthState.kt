package com.example.canastaapp.auth.presentation

import androidx.compose.runtime.Immutable

@Immutable
data class AuthState(
    val username: String = "",
    val password: String = "",
    val isAuthenticated: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
    val usernameTouched: Boolean = false,
    val passwordTouched: Boolean = false,
)
