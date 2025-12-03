package com.example.canastaapp.producer.data.network

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class Producer(
    val id: Int,
    val name: String,
    val comunidad_id: JsonElement
)