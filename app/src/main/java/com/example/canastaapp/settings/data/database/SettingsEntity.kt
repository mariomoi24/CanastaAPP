package com.example.canastaapp.settings.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "settings")
data class SettingsEntity(
    @PrimaryKey
    val id: Int = 1, // Single row
    val ip: String,
    val port: String,
    val databaseName: String
)
