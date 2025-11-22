package com.example.canastaapp.auth.domain

import android.util.Log
import com.example.canastaapp.auth.data.network.AuthRequest
import com.example.canastaapp.auth.data.network.AuthResponse
import com.example.canastaapp.core.data.network.api.Endpoints
import com.example.canastaapp.core.data.network.constructUrl
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.core.domain.onError
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class RemoteAuthDataSource(
    private val httpsClient: HttpClient,
) : AuthDataSource {
    override suspend fun login(
        authRequest: AuthRequest
    ): Result<AuthResponse, NetworkError> {
        return safeCall<AuthResponse> {
            httpsClient.post(
                urlString = constructUrl(Endpoints.AUTH),
            ) {
                setBody(authRequest)
            }
        }.map { response ->
            response
        }
    }
}