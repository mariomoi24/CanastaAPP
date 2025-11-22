package com.example.canastaapp.core.data.network

import kotlinx.serialization.Serializable

/**
* Contenedor común para respuestas paginadas de cualquier tipo de contenido.
* @created 2025-11-22
* @modified 2025-11-22
*/
@Serializable
data class PaginatedResponse<T>(
    val content: List<T>,
    val totalElements: Int,
    val totalPages: Int,
    val last: Boolean,
    val first: Boolean,
    val numberOfElements: Int,
    val size: Int,
    val number: Int,
    val sort: String,
    val empty: Boolean
)
