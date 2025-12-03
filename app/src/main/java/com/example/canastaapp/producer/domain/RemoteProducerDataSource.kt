package com.example.canastaapp.producer.domain

import com.example.canastaapp.core.data.network.Endpoints
import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.core.data.network.UrlProvider
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.producer.data.database.ProducerEntity
import com.example.canastaapp.producer.data.network.Producer
import com.example.canastaapp.producer.domain.mapper.toDomain
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.headers
import io.ktor.client.request.url
import io.ktor.http.HttpHeaders

class RemoteProducerDataSource(
    private val httpsClient: HttpClient,
    private val urlProvider: UrlProvider
) : ProducerDataSource {
    override suspend fun getAll(token: String): Result<PaginatedResponse<ProducerEntity>, NetworkError> {
        require(token.isNotBlank()) { "Bearer token inválido" }
        return safeCall<PaginatedResponse<Producer>> {
            httpsClient.get {
                url(urlProvider.constructUrl(Endpoints.PRODUCERS + Endpoints.Fields.PRODUCER_FIELDS))
                headers {
                    append(HttpHeaders.Authorization, Endpoints.BEARER + token)
                    header(HttpHeaders.AcceptEncoding, "identity")
                }
            }
        }.map { response ->
            response.toDomain()
        }
    }
}
