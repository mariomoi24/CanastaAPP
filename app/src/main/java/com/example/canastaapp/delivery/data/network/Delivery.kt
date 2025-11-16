package com.example.canastaapp.delivery.data.network

import kotlinx.serialization.Serializable

@Serializable
data class Delivery(
    val id: Int,
    val nombre: String
)