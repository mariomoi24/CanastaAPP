package com.example.canastaapp.delivery.data

import kotlinx.serialization.Serializable

@Serializable
data class Delivery(
    val id: Int,
    val nombre: String
)