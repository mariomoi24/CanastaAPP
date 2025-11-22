package com.example.canastaapp.auth.domain

import com.example.canastaapp.auth.data.database.AuthEntity
import com.example.canastaapp.core.domain.ResultDatabase
import kotlinx.coroutines.flow.Flow

/**
 * Contrato para operaciones de autenticación a nivel de datos.
 *
 * Define la abstracción entre la capa de datos (DAO, red) y la capa de dominio/presentación.
 *
 * @created 2025-10-27
 * @modified 2025-10-31
 */
interface AuthRepository {
    suspend fun insertAuth(entity: AuthEntity): ResultDatabase<Long>
    suspend fun logout(): ResultDatabase<Boolean>
    fun isAuthenticated(): Flow<Boolean>
    fun getToken() : Flow<String?>
    fun getAuth(): Flow<AuthEntity?>
}