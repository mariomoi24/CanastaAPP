package com.example.canastaapp.auth.data.network

import kotlinx.serialization.Serializable

@Serializable
data class AuthRequest(
    val method: String = "credentials",
    val database: String,
    val username: String,
    val password: String
)