package com.example.canastaapp.auth.presentation

data class AuthState(
    val username: String = "",
    val password: String = "",
    val isAuthenticated: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
)
