package com.example.canastaapp.community.domain

import com.example.canastaapp.community.data.database.CommunityEntity
import com.example.canastaapp.community.data.network.Community
import com.example.canastaapp.community.domain.mapper.toDomain
import com.example.canastaapp.core.data.network.Endpoints
import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.core.data.network.UrlProvider
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.url
import io.ktor.http.HttpHeaders

class RemoteCommunityDataSource(
    private val httpsClient: HttpClient,
    private val urlProvider: UrlProvider
) : CommunityDataSource {
    override suspend fun getAll(token: String): Result<PaginatedResponse<CommunityEntity>, NetworkError> {
        require(token.isNotBlank()) { "Bearer token inválido" }
        return safeCall<PaginatedResponse<Community>> {
            httpsClient.get {
                url(urlProvider.constructUrl(Endpoints.COMMUNITIES + Endpoints.Fields.COMMUNITY_FIELDS))
                headers {
                    append(HttpHeaders.Authorization, Endpoints.BEARER + token)
                }
            }
        }.map { response ->
            response.toDomain()
        }
    }
}