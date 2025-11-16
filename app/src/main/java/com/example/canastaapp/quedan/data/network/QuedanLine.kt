package com.example.canastaapp.quedan.data.network

import kotlinx.serialization.Serializable

@Serializable
data class QuedanLine(
    val id: Int? = null,
    val quedan_id: Int,
    val producto_id: Int,
    val product_uom_id: Int,
    val cantidad: Double
)
