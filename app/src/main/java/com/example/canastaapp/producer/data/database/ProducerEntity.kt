package com.example.canastaapp.producer.data.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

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