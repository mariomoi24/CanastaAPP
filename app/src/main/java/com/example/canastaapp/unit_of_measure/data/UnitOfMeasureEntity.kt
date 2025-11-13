package com.example.canastaapp.unit_of_measure.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad Room para representar una unidad de medida (uom.uom).
 *
 * Contiene los campos mínimos usados por el modelo REST `/rest/models/uom.uom`:
 * id y name. Diseñada para ser usada como referencia desde productos y otros modelos.
 *
 * @author Diego Rubi
 * @created 2025-10-31
 * @modified 2025-11-13
 *
 * @example
 * ```kotlin
 * val uom = UnitOfMeasureEntity(id = 2L, name = "kg")
 * ```
 */
// Usar nombres totalmente calificados para evitar conflictos de importación
@Entity(tableName = "uoms")
data class UnitOfMeasureEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: Long,

    @ColumnInfo(name = "name")
    val name: String
)