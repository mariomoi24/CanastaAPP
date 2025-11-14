package com.example.canastaapp.core.data.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class Community(
    val id: Int,
    val nombre: String
)
