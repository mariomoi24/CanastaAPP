package com.example.canastaapp.core.data.network.dto

import kotlinx.serialization.Serializable
import kotlinx.serialization.KSerializer
import kotlinx.serialization.PrimitiveKind
import kotlinx.serialization.PrimitiveSerialDescriptor
import kotlinx.serialization.SerialDescriptor
import kotlinx.serialization.Serializer
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

@Serializable
data class Product(
    val id: Int,
    val name: String,
    val uom_id: List<UnitOfMeasure>
)

@Serializer(forClass = UnitOfMeasure::class)
object UnitOfMeasureSerializer : KSerializer<UnitOfMeasure> {
    override val descriptor: SerialDescriptor = 
        PrimitiveSerialDescriptor("UnitOfMeasure", PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: UnitOfMeasure) {
        encoder.encodeString("${value.id},${value.name}")
    }

    override fun deserialize(decoder: Decoder): UnitOfMeasure {
        val (id, name) = decoder.decodeString().split(",")
        return UnitOfMeasure(id.toInt(), name)
    }
}