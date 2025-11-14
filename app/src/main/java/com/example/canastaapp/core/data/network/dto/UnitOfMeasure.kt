package com.example.canastaapp.core.data.network.dto

import kotlinx.serialization.Serializable
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

@Serializable
data class UnitOfMeasure(
    val id: Int,
    val name: String,
    val category_id: CategoryId
)

@Serializable
data class CategoryId(
    val id: Int,
    val name: String
)

@Serializer(forClass = CategoryId::class)
object CategoryIdSerializer : KSerializer<CategoryId> {
    override val descriptor: SerialDescriptor = 
        PrimitiveSerialDescriptor("CategoryId", PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: CategoryId) {
        encoder.encodeString("${value.id},${value.name}")
    }

    override fun deserialize(decoder: Decoder): CategoryId {
        val (id, name) = decoder.decodeString().split(",")
        return CategoryId(id.toInt(), name)
    }
}

// Extension function to handle the list conversion
fun List<Any>.toCategoryId(): CategoryId {
    return if (this.size >= 2) {
        CategoryId(
            id = (this[0] as? Number)?.toInt() ?: 0,
            name = (this[1] as? String) ?: ""
        )
    } else {
        CategoryId(0, "")
    }
}