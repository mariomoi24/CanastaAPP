package com.example.canastaapp.delivery.domain

import com.example.canastaapp.core.data.network.Endpoints
import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.core.data.network.UrlProvider
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.delivery.data.database.DeliveryEntity
import com.example.canastaapp.delivery.data.network.Delivery
import com.example.canastaapp.delivery.domain.mapper.toDomain
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.url
import io.ktor.http.HttpHeaders

class RemoteDeliveryDataSource(
    private val httpsClient: HttpClient,
    private val urlProvider: UrlProvider
) : DeliveryDataSource {
    override suspend fun getAll(token: String): Result<PaginatedResponse<DeliveryEntity>, NetworkError> {
        require(token.isNotBlank()) { "Bearer token inválido" }
        return safeCall<PaginatedResponse<Delivery>> {
            httpsClient.get {
                url(urlProvider.constructUrl(Endpoints.DELIVERIES + Endpoints.Fields.DELIVERY_FIELDS))
                headers {
                    append(HttpHeaders.Authorization, Endpoints.BEARER + token)
                }
            }
        }.map { response ->
            response.toDomain()
        }
    }
}
