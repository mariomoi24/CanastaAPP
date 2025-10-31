package com.example.canastaapp.core.data.database

import android.content.Context
import androidx.room.Room
import com.example.canastaapp.auth.data.AuthDao
import kotlin.jvm.java

class DatabaseModule {
    fun provideAuthDao(appDatabase: AppDatabase): AuthDao {
        return appDatabase.authDao()
    }


    fun provideTodoDatabase(appContext: Context): AppDatabase {
        return Room.databaseBuilder(appContext, AppDatabase::class.java, "CanastaApp")
            .build()
    }
}