package com.example.canastaapp.community.data.network

import kotlinx.serialization.Serializable

@Serializable
data class Community(
    val id: Int,
    val nombre: String
)