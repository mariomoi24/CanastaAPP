package com.example.canastaapp.auth.domain

import com.example.canastaapp.auth.data.AuthDao
import com.example.canastaapp.auth.data.AuthEntity
import com.example.canastaapp.core.domain.Result

/**
 * Implementación de AuthRepository que delega en AuthDao.
 *
 * Aplica manejo de errores y transforma resultados de Room a [com.example.canastaapp.core.domain.Result].
 *
 * @created 2025-10-27
 * @modified 2025-10-31
 */
class AuthRepositoryImpl(
    private val dao: AuthDao
) : AuthRepository {

    override suspend fun insertAuth(entity: AuthEntity): Result<Long> {
        return try {
            val id = dao.upsertSingle(entity)
            Result.Success(id)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun isAuthenticated(): Result<Boolean> {
        return try {
            val isAuthenticated = dao.getAuth() != null
            Result.Success(isAuthenticated)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun logout(): Result<Boolean> {
        return try {
            dao.deleteAll()
            Result.Success(true)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}