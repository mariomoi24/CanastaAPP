package com.example.canastaapp.community.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad Room para representar una comunidad (sv.comunidad)
 *
 * Campos: id y nombre.
 *
 * @created 2025-10-31
 * @modified 2025-10-31
 */
@Entity(tableName = "communities")
data class CommunityEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: Long,

    @ColumnInfo(name = "nombre")
    val name: String
)