package com.example.canastaapp.unit_of_measure.data

import kotlinx.serialization.Serializable

@Serializable
data class UnitOfMeasure(
    val id: Int,
    val name: String,
    val category_id: CategoryId
)

@Serializable
data class CategoryId(
    val id: Int,
    val name: String
)
