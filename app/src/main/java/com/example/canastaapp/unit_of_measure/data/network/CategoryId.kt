package com.example.canastaapp.unit_of_measure.data.network

import kotlinx.serialization.Serializable

@Serializable
data class CategoryId(
    val id: Int,
    val name: String
)
