package com.example.canastaapp.delivery.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad Room para representar una entrega (entrega).
 *
 * Campos: id (Long) y nombre (String). Diseñada para ser usada como referencia
 * desde quedan y otros modelos que requieren agrupar datos por entrega.
 *
 * @author Diego Rubi
 * @created 2025-10-31
 * @modified 2025-11-13
 *
 * @example
 * ```kotlin
 * val delivery = DeliveryEntity(id = 10L, name = "Entrega Martes")
 * ```
 */
@Entity(tableName = "deliveries")
data class DeliveryEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: Long,

    @ColumnInfo(name = "name")
    val name: String
)