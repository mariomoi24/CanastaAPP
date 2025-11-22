package com.example.canastaapp.product.data.network

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class Product(
    val id: Int,
    val name: String,
    val uom_id: List<JsonElement>
)