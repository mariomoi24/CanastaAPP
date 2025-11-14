package com.example.canastaapp.core.data.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class Quedan(
    val id: Int? = null,
    val numero: String,
    val fecha: String, // Formato: YYYY-MM-DD
    val contacto_id: Int,
    val entrega_id: Int
)

@Serializable
data class QuedanLine(
    val id: Int? = null,
    val quedan_id: Int,
    val producto_id: Int,
    val product_uom_id: Int,
    val cantidad: Double
)
