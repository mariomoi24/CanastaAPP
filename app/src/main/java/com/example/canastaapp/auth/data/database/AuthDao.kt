package com.example.canastaapp.auth.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

@Dao
interface AuthDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(auth: AuthEntity): Long

    @Query("SELECT * FROM AuthEntity LIMIT 1")
    suspend fun getAuth(): AuthEntity?

    @Query("SELECT * FROM AuthEntity LIMIT 1")
    fun getAuthFlow(): Flow<AuthEntity?>

    fun getToken() : Flow <String?> = getAuthFlow().map { it?.token }

    fun isAuthenticatedFlow(): Flow<Boolean> = getAuthFlow().map { it != null }

    @Query("DELETE FROM AuthEntity")
    suspend fun deleteAll(): Int

    @Transaction
    suspend fun upsertSingle(auth: AuthEntity): Long {
        deleteAll()
        return insert(auth)
    }
}