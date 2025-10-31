package com.example.canastaapp.core.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.canastaapp.auth.data.AuthDao
import com.example.canastaapp.auth.data.AuthEntity

@Database(
    entities = [
        AuthEntity::class
    ],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    // DAO
    abstract fun authDao(): AuthDao

}