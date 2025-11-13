package com.example.canastaapp.producer.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad Room para representar un productor (res.partner filtrado por is_productor=true).
 *
 * Incluye los campos mínimos: id, name, communityId y isProducer. La bandera `isProducer` permite
 * identificar la entidad como productor según el filtro del backend.
 *
 * @author Diego Rubi
 * @created 2025-10-31
 * @modified 2025-11-13
 *
 * @example
 * ```kotlin
 * val producer = ProducerEntity(id = 1L, name = "Juan", communityId = 5L, isProducer = true)
 * ```
 */
@Entity(tableName = "producers")
data class ProducerEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: Long,

    @ColumnInfo(name = "name")
    val name: String,

    @ColumnInfo(name = "comunidad_id")
    val communityId: Long? = null,

    @ColumnInfo(name = "is_productor")
    val isProducer: Boolean = true
)