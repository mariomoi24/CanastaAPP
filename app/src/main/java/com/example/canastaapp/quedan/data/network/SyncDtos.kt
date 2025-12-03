package com.example.canastaapp.quedan.data.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class QuedanRequest(
    val numero: String,
    val fecha: String,
    @SerialName("contacto_id") val contactoId: Long,
    @SerialName("entrega_id") val entregaId: Long,
    @SerialName("comunidad_id") val communityId: Long
)

@Serializable
data class QuedanResponse(
    val message: String,
    val id: Long
)

@Serializable
data class QuedanLineRequest(
    @SerialName("quedan_id") val quedanId: Long,
    @SerialName("producto_id") val productoId: Long,
    @SerialName("product_uom_id") val productUomId: Long,
    val cantidad: Int
)

@Serializable
data class QuedanValidationResponse(
    val content: List<QuedanValidationItem>
)

@Serializable
data class QuedanValidationItem(
    val id: Long,
    val numero: String
)
