package com.example.canastaapp.community.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad Room para representar una comunidad (sv.comunidad).
 *
 * Campos: id (Long) y nombre (String). Diseñada para ser usada como referencia
 * desde productores y otros modelos que requieren agrupar datos por comunidad.
 *
 * @author Diego Rubi
 * @created 2025-10-31
 * @modified 2025-11-13
 *
 * @example
 * ```kotlin
 * val community = CommunityEntity(id = 5L, name = "Comunidad Central")
 * ```
 */
@Entity(tableName = "communities")
data class CommunityEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: Long,

    @ColumnInfo(name = "nombre")
    val name: String
)