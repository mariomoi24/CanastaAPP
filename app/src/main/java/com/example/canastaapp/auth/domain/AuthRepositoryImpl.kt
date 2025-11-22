package com.example.canastaapp.auth.domain

import com.example.canastaapp.auth.data.database.AuthDao
import com.example.canastaapp.auth.data.database.AuthEntity
import com.example.canastaapp.core.domain.ResultDatabase
import kotlinx.coroutines.flow.Flow

/**
 * Implementación de AuthRepository que delega en AuthDao.
 *
 * Aplica manejo de errores y transforma resultados de Room a [com.example.canastaapp.core.domain.ResultDatabase].
 *
 * @created 2025-10-27
 * @modified 2025-10-31
 */
class AuthRepositoryImpl(
    private val dao: AuthDao
) : AuthRepository {

    override fun isAuthenticated(): Flow<Boolean> = dao.isAuthenticatedFlow()
    override fun getAuth(): Flow<AuthEntity?> = dao.getAuthFlow()
    override fun getToken(): Flow<String?> = dao.getToken()

    override suspend fun insertAuth(entity: AuthEntity): ResultDatabase<Long> {
        return try {
            val id = dao.upsertSingle(entity)
            ResultDatabase.Success(id)
        } catch (e: Exception) {
            ResultDatabase.Error(e)
        }
    }

    override suspend fun logout(): ResultDatabase<Boolean> {
        return try {
            dao.deleteAll()
            ResultDatabase.Success(true)
        } catch (e: Exception) {
            ResultDatabase.Error(e)
        }
    }
}