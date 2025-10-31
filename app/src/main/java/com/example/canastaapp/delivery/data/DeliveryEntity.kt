package com.example.canastaapp.delivery.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad Room para representar una entrega (entrega)
 *
 * Campos: id y nombre.
 *
 * @created 2025-10-31
 * @modified 2025-10-31
 */
@Entity(tableName = "deliveries")
data class DeliveryEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: Long,

    @ColumnInfo(name = "name")
    val name: String
)