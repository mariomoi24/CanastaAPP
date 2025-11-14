package com.example.canastaapp.core.data.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class Producer(
    val id: Int,
    val name: String,
    val comunidad_id: Boolean
)
