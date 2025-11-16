package com.example.canastaapp.product.data.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad Room para representar un producto.
 *
 * Campos: id (Long), name (String), standardPrice (Double), uomId (Long)
 *
 * @created 2025-10-31
 * @modified 2025-11-13
 */
@Entity(tableName = "product")
data class ProductEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: Long,

    @ColumnInfo(name = "name")
    val name: String,

    @ColumnInfo(name = "standard_price")
    val standardPrice: Double = 0.0,

    @ColumnInfo(name = "uom_id")
    val uomId: Long
)
