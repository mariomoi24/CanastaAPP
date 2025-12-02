package com.example.canastaapp.community.domain

import com.example.canastaapp.community.data.database.CommunityEntity
import com.example.canastaapp.community.data.network.Community
import com.example.canastaapp.core.data.network.Endpoints
import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.core.data.network.constructUrl
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.community.domain.mapper.toDomain
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.url
import io.ktor.http.HttpHeaders
import io.ktor.http.headers

class RemoteCommunityDataSource(
    private val httpsClient: HttpClient,
) : CommunityDataSource {
    override suspend fun getAll(token: String): Result< PaginatedResponse<CommunityEntity>, NetworkError> {
        return safeCall< PaginatedResponse<Community>> {
            httpsClient.get {
                url(constructUrl(Endpoints.COMMUNITIES))
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
            }
        }.map { response ->
            response.toDomain()
        }
    }
}