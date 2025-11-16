package com.example.canastaapp.auth.data.network

import kotlinx.serialization.Serializable

@Serializable
data class AuthResponse(
    val token: String
)