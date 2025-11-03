package com.example.canastaapp.auth.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction

/**
 * DAO para operaciones básicas de autenticación en la base de datos (AuthEntity)
 *
 * Provee operaciones CRUD mínimas: insertar, obtener por username y eliminar.
 * Además expone una operación transaccional `upsertSingle` que garantiza que
 * solo exista una fila en la tabla de autenticación (útil para sesiones locales
 * donde sólo se permite un usuario activo a la vez).
 *
 * @created 2025-10-27
 * @modified 2025-11-03
 */
@Dao
interface AuthDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(auth: AuthEntity): Long

    @Query("SELECT * FROM AuthEntity")
    suspend fun getAuth(): AuthEntity?


    @Query("DELETE FROM AuthEntity")
    suspend fun deleteAll(): Int

    @Transaction
    suspend fun upsertSingle(auth: AuthEntity): Long {
        deleteAll()
        return insert(auth)
    }
}