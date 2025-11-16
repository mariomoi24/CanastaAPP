package com.example.canastaapp.unit_of_measure.data.network

import kotlinx.serialization.Serializable

@Serializable
data class UnitOfMeasure(
    val id: Int,
    val name: String,
    val category_id: CategoryId
)