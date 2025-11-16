package com.example.canastaapp.quedan.data.network

import kotlinx.serialization.Serializable

@Serializable
data class Quedan(
    val id: Int? = null,
    val numero: String,
    val fecha: String, // Formato: YYYY-MM-DD
    val contacto_id: Int,
    val entrega_id: Int
)

