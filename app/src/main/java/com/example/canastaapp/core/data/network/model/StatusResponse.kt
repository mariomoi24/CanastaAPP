package com.example.canastaapp.core.data.network.model

import kotlinx.serialization.Serializable

@Serializable
data class StatusResponse(
    val status: Int,
    val message: String,
    val database: Boolean? = null,
    val database_name: String? = null,
    val error: String? = null
)
