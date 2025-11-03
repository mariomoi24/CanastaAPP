package com.example.canastaapp.auth.domain

import androidx.lifecycle.viewModelScope
import com.example.canastaapp.auth.data.AuthDao
import com.example.canastaapp.auth.data.AuthEntity
import com.example.canastaapp.core.domain.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.stateIn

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

    override fun isAuthenticated(): Flow<Boolean> = dao.isAuthenticatedFlow()

    override suspend fun insertAuth(entity: AuthEntity): Result<Long> {
        return try {
            val id = dao.upsertSingle(entity)
            Result.Success(id)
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