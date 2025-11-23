package com.example.canastaapp.producer.domain

import com.example.canastaapp.core.data.network.Endpoints
import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.core.data.network.constructUrl
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.producer.data.database.ProducerEntity
import com.example.canastaapp.producer.data.network.Producer
import io.ktor.client.HttpClient
import io.ktor.client.request.get

class RemoteProducerDataSource(
    private val httpsClient: HttpClient,
) : ProducerDataSource {
    override suspend fun getAll(): Result<PaginatedResponse<ProducerEntity>, NetworkError> {
        return safeCall<PaginatedResponse<Producer>> {
            httpsClient.get(
                urlString = constructUrl(Endpoints.PRODUCERS + "?fields=${Endpoints.Fields.PRODUCER_FIELDS}"),
            )
        }.map { response ->
            response.toDomain()
        }
    }
}

private fun PaginatedResponse<Producer>.toDomain(): PaginatedResponse<ProducerEntity> {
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

fun Producer.toDomain(): ProducerEntity {
    return ProducerEntity(
        id = id.toLong(),
        name = name,
        communityId = if (comunidad_id) 1L else null, // 🎯 Si es true, asigna comunidad genérica
        isProducer = true
    )
}


