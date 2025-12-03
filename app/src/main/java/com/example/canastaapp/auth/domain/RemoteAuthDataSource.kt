package com.example.canastaapp.auth.domain

import com.example.canastaapp.auth.data.network.AuthRequest
import com.example.canastaapp.auth.data.network.AuthResponse
import com.example.canastaapp.core.data.network.Endpoints
import com.example.canastaapp.core.data.network.UrlProvider
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class RemoteAuthDataSource(
    private val httpsClient: HttpClient,
    private val urlProvider: UrlProvider
) : AuthDataSource {
    override suspend fun login(
        authRequest: AuthRequest
    ): Result<AuthResponse, NetworkError> {
        return safeCall<AuthResponse> {
            httpsClient.post(
                urlString = urlProvider.constructUrl(Endpoints.AUTH),
            ) {
                setBody(authRequest)
            }
        }.map { response ->
            response
        }
    }
}