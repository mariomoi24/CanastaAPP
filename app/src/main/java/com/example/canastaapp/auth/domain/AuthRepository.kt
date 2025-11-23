package com.example.canastaapp.auth.domain

import com.example.canastaapp.auth.data.database.AuthEntity
import com.example.canastaapp.core.domain.ResultDatabase
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun insertAuth(entity: AuthEntity): ResultDatabase<Long>
    suspend fun logout(): ResultDatabase<Boolean>
    fun isAuthenticated(): Flow<Boolean>
    fun getToken() : Flow<String?>
    fun getAuth(): Flow<AuthEntity?>
}