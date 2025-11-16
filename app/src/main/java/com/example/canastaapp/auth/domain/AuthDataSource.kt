package com.example.canastaapp.auth.domain

import com.example.canastaapp.auth.data.network.AuthRequest
import com.example.canastaapp.auth.data.network.AuthResponse
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result

interface AuthDataSource {
    suspend fun login(authRequest: AuthRequest): Result<AuthResponse, NetworkError>
}