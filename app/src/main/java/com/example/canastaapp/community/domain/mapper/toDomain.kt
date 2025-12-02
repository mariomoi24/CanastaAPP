package com.example.canastaapp.community.domain.mapper

import com.example.canastaapp.community.data.database.CommunityEntity
import com.example.canastaapp.community.data.network.Community
import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.delivery.data.database.DeliveryEntity
import com.example.canastaapp.delivery.data.network.Delivery

fun PaginatedResponse<Community>.toDomain(): PaginatedResponse<CommunityEntity> {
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

private fun Community.toDomain(): CommunityEntity {
    return CommunityEntity(
        id = id.toLong(),
        name = nombre,
    )
}

