package com.example.canastaapp.core.data.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class Delivery(
    val id: Int,
    val nombre: String
)
