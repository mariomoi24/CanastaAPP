package com.example.canastaapp.producer.data.network

import kotlinx.serialization.Serializable

@Serializable
data class Producer(
    val id: Int,
    val name: String,
    val comunidad_id: Boolean
)