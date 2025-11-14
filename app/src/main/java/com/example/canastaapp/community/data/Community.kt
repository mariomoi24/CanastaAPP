package com.example.canastaapp.community.data

import kotlinx.serialization.Serializable

@Serializable
data class Community(
    val id: Int,
    val nombre: String
)