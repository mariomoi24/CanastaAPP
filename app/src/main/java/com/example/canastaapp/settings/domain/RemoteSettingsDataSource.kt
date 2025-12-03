package com.example.canastaapp.settings.domain

import com.example.canastaapp.core.data.network.Endpoints
import com.example.canastaapp.core.data.network.model.StatusResponse
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import io.ktor.client.HttpClient
import io.ktor.client.request.get

class RemoteSettingsDataSource(
    private val httpClient: HttpClient
) : SettingsDataSource {
    override suspend fun checkStatus(ip: String, port: String): Result<StatusResponse, NetworkError> {
        val baseUrl = "http://$ip:$port"
        val url = "$baseUrl${Endpoints.STATUS}"
        
        return safeCall {
            httpClient.get(url)
        }
    }
}
