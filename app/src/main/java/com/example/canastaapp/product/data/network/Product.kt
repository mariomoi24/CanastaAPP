package com.example.canastaapp.product.data.network

import com.example.canastaapp.unit_of_measure.data.network.UnitOfMeasure
import kotlinx.serialization.Serializable

@Serializable
data class Product(
    val id: Int,
    val name: String,
    val uom_id: List<UnitOfMeasure>
)