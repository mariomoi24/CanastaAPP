package com.example.canastaapp.auth.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface AuthDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(auth: AuthEntity)

    @Query("SELECT * FROM AuthEntity WHERE username = :username")
    suspend fun getAuth(username: String): AuthEntity?

    @Query("DELETE FROM AuthEntity WHERE username = :username")
    suspend fun delete(username: String)


}