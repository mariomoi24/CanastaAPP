package com.example.canastaapp.auth.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

/**
 * DAO para operaciones básicas de autenticación en la base de datos (AuthEntity)
 *
 * Provee operaciones CRUD mínimas: insertar, obtener por username y eliminar.
 *
 * @created 2025-10-27
 * @modified 2025-10-31
 */
@Dao
interface AuthDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(auth: AuthEntity) : Long


    @Query("SELECT * FROM AuthEntity WHERE username = :username")
    suspend fun getAuth(username: String): AuthEntity?

    @Query("DELETE FROM AuthEntity WHERE username = :username")
    suspend fun delete(username: String)
}