package com.example.canastaapp.producer.domain.mapper

import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.producer.data.database.ProducerEntity
import com.example.canastaapp.producer.data.network.Producer

fun PaginatedResponse<Producer>.toDomain(): PaginatedResponse<ProducerEntity> {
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

private fun Producer.toDomain(): ProducerEntity {
    return ProducerEntity(
        id = id.toLong(),
        name = name,
        communityId = if (comunidad_id) 1L else null,
        isProducer = true
    )
}

