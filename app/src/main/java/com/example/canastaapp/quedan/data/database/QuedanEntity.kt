package com.example.canastaapp.quedan.data.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "quedan")

data class QuedanEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "local_id")
    val localId: Long = 0L,

    @ColumnInfo(name = "id")
    val id: Long? = null,

    @ColumnInfo(name = "numero")
    val numero: String,

    @ColumnInfo(name = "fecha")
    val fecha: String,

    @ColumnInfo(name = "contacto_id")
    val contactoId: Long,

    @ColumnInfo(name = "entrega_id")
    val entregaId: Long,

    @ColumnInfo(name = "community_id")
    val communityId: Long,

    @ColumnInfo(name = "is_synced")
    val isSynced: Boolean = false
)
