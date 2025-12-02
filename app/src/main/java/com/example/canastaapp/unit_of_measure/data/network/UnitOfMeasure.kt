/**
 * @file UnitOfMeasure.kt
 * @description Modelos de red para Unidad de Medida y categoría. Soporta deserialización cuando `category_id` viene como arreglo [id, name] o como objeto {id, name}.
 * @created 2025-12-01
 * @modified 2025-12-01
 * @module UnitOfMeasure/data/network
 */

package com.example.canastaapp.unit_of_measure.data.network

import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.descriptors.element
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.JsonEncoder
import kotlinx.serialization.json.jsonPrimitive

/**
 * Representa una unidad de medida recibida desde la API.
 *
 * @property id Identificador de la unidad.
 * @property name Nombre legible de la unidad.
 * @property category_id Categoría asociada (puede venir como entero id, arreglo [id, name] o como objeto).
 */
@Serializable
data class UnitOfMeasure(
    val id: Int,
    val name: String,
    val category_id: Category
)

/**
 * Representa una categoría asociada a una unidad de medida.
 * Este objeto usa un serializador personalizado para aceptar formas de JSON variadas.
 *
 * @property id Identificador de la categoría.
 * @property name Nombre de la categoría.
 */
@Serializable(with = CategorySerializer::class)
data class Category(
    val id: Int,
    val name: String
)

/**
 * Serializador personalizado para `Category`.
 * Acepta las siguientes formas JSON:
 *  - Array: [id, name]
 *  - Objeto: { "id": id, "name": "..." }
 */
object CategorySerializer : KSerializer<Category> {
    override val descriptor: SerialDescriptor = buildClassSerialDescriptor("Category") {
        element<Int>("id")
        element<String>("name")
    }

    override fun deserialize(decoder: Decoder): Category {
        if (decoder !is JsonDecoder) {
            throw SerializationException("CategorySerializer requiere JsonDecoder")
        }

        val jsonElement: JsonElement = decoder.decodeJsonElement()

        return when (jsonElement) {
            is JsonArray -> {
                val idElem = jsonElement.getOrNull(0)
                    ?: throw SerializationException("Category array missing id")
                val nameElem = jsonElement.getOrNull(1)

                val id = try {
                    idElem.jsonPrimitive.content.toIntOrNull()
                        ?: throw SerializationException("Category id must be an integer")
                } catch (e: Exception) {
                    throw SerializationException("Category id must be an integer", e)
                }

                val name = nameElem?.jsonPrimitive?.content ?: ""

                Category(id = id, name = name)
            }

            is JsonObject -> {
                val idElem = jsonElement["id"]
                    ?: throw SerializationException("Category object missing 'id'")
                val nameElem = jsonElement["name"]

                val id = try {
                    idElem.jsonPrimitive.content.toIntOrNull()
                        ?: throw SerializationException("Category id must be an integer")
                } catch (e: Exception) {
                    throw SerializationException("Category id must be an integer", e)
                }

                val name = nameElem?.jsonPrimitive?.content ?: ""

                Category(id = id, name = name)
            }

            is JsonPrimitive -> {
                // Viene solo el id como primitivo (ej: 6)
                val id = jsonElement.content.toIntOrNull()
                    ?: throw SerializationException("Category id must be an integer")
                Category(id = id, name = "")
            }

            else -> throw SerializationException("Unexpected JSON for Category: $jsonElement")
        }
    }

    override fun serialize(encoder: Encoder, value: Category) {
        if (encoder !is JsonEncoder) {
            throw SerializationException("CategorySerializer requires JsonEncoder")
        }

        // Serializamos como arreglo [id, name] para mantener compatibilidad con el API mostrado.
        val jsonArray = JsonArray(listOf(JsonPrimitive(value.id), JsonPrimitive(value.name)))
        encoder.encodeJsonElement(jsonArray)
    }
}
