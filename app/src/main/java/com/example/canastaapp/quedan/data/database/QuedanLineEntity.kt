package com.example.canastaapp.quedan.data.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "quedan_lines",
    foreignKeys = [
        ForeignKey(
            entity = QuedanEntity::class,
            parentColumns = ["local_id"],
            childColumns = ["quedan_local_id"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class QuedanLineEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,

    @ColumnInfo(name = "quedan_local_id")
    val quedanLocalId: Long,

    @ColumnInfo(name = "product_id")
    val productId: Long,

    @ColumnInfo(name = "uom_id")
    val uomId: Long,

    @ColumnInfo(name = "quantity")
    val quantity: Int
)
