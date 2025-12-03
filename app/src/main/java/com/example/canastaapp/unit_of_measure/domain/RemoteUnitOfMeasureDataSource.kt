package com.example.canastaapp.unit_of_measure.domain

import com.example.canastaapp.core.data.network.Endpoints
import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.core.data.network.UrlProvider
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
import com.example.canastaapp.unit_of_measure.data.network.UnitOfMeasure
import com.example.canastaapp.unit_of_measure.domain.mapper.toDomain
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.url
import io.ktor.http.HttpHeaders

class RemoteUnitOfMeasureDataSource(
    private val httpsClient: HttpClient,
    private val urlProvider: UrlProvider
) : UnitOfMeasureDataSource {
    override suspend fun getAll(token: String): Result<PaginatedResponse<UnitOfMeasureEntity>, NetworkError> {
        require(token.isNotBlank()) { "Bearer token inválido" }
        return safeCall<PaginatedResponse<UnitOfMeasure>> {
            httpsClient.get {
                url(urlProvider.constructUrl(Endpoints.UNITS_OF_MEASURE + Endpoints.Fields.UOM_FIELDS))
                headers {
                    append(HttpHeaders.Authorization, Endpoints.BEARER + token)
                }
            }
        }.map { response ->
            response.toDomain()
        }
    }
}
