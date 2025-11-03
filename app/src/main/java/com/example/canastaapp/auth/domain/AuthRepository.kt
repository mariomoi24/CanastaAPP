package com.example.canastaapp.auth.domain

import com.example.canastaapp.auth.data.AuthEntity
import com.example.canastaapp.core.domain.Result

/**
 * Contrato para operaciones de autenticación a nivel de datos.
 *
 * Define la abstracción entre la capa de datos (DAO, red) y la capa de dominio/presentación.
 *
 * @created 2025-10-27
 * @modified 2025-10-31
 */
interface AuthRepository {
    suspend fun insertAuth(entity: AuthEntity): Result<Long>
    suspend fun isAuthenticated(): Result<Boolean>
    suspend fun logout(): Result<Boolean>
}