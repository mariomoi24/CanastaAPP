package com.example.canastaapp.auth.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * DAO para operaciones básicas de autenticación en la base de datos (AuthEntity)
 *
 * Provee operaciones CRUD mínimas: insertar, obtener y eliminar. Además expone
 * un Flow reactivo que emite cambios en la tabla de autenticación, de modo
 * que la UI o ViewModel pueden hacer collect y permanecer escuchando el
 * estado de login en tiempo real.
 *
 * Esta tabla está pensada para almacenar sólo una persona activa. Use
 * [upsertSingle] para garantizar que exista como máximo una fila.
 *
 * @created 2025-10-27
 * @modified 2025-11-03
 */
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