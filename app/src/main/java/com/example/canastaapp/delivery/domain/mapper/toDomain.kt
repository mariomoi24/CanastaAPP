package com.example.canastaapp.delivery.domain.mapper

import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.delivery.data.database.DeliveryEntity
import com.example.canastaapp.delivery.data.network.Delivery

fun PaginatedResponse<Delivery>.toDomain(): PaginatedResponse<DeliveryEntity> {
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

private fun Delivery.toDomain(): DeliveryEntity {
    return DeliveryEntity(
        id = id.toLong(),
        name = nombre,
    )
}

