package com.example.canastaapp.auth.data

import kotlinx.serialization.Serializable

@Serializable
data class AuthRequest(
    val method: String = "credentials",
    val database: String,
    val username: String,
    val password: String
)

@Serializable
data class AuthResponse(
    val token: String
)
