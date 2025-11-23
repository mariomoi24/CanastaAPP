package com.example.canastaapp.unit_of_measure.domain

import com.example.canastaapp.core.data.network.Endpoints
import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.core.data.network.constructUrl
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
import com.example.canastaapp.unit_of_measure.data.network.UnitOfMeasure
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.url
import io.ktor.http.HttpHeaders

class RemoteUnitOfMeasureDataSource(
    private val httpsClient: HttpClient,
) : UnitOfMeasureDataSource {
    override suspend fun getAll(token: String): Result<PaginatedResponse<UnitOfMeasureEntity>, NetworkError> {
        require(token.isNotBlank()) { "Bearer token inválido" }

        return safeCall<PaginatedResponse<UnitOfMeasure>> {
            httpsClient.get {
                url(constructUrl(Endpoints.UNITS_OF_MEASURE + "?fields=${Endpoints.Fields.UOM_FIELDS}"))
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
            }
        }.map { response ->
            response.toDomain()
        }
    }
}

private fun PaginatedResponse<UnitOfMeasure>.toDomain(): PaginatedResponse<UnitOfMeasureEntity> {
    return PaginatedResponse(
        content = content.map { it.toDomain() },
        totalElements = totalElements,
        totalPages = totalPages,
        last = last,
        first = first,
        numberOfElements = numberOfElements,
        size = size,
        number = number,
        sort = sort,
        empty = empty
    )
}

fun UnitOfMeasure.toDomain(): UnitOfMeasureEntity {
    return UnitOfMeasureEntity(
        id = id.toLong(),
        name = name
    )
}

