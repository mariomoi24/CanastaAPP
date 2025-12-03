package com.example.canastaapp.producer.domain.mapper

import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.producer.data.database.ProducerEntity
import com.example.canastaapp.producer.data.network.Producer
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.booleanOrNull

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
        communityId = parseCommunityIdToBoolean(comunidad_id)
    )
}

private fun parseCommunityIdToBoolean(json: JsonElement): Boolean {
    if (json is JsonPrimitive) {
        val boolVal = json.booleanOrNull
        return !(boolVal == false)
    }
    return true
}
