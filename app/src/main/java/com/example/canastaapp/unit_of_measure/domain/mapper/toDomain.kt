package com.example.canastaapp.unit_of_measure.domain.mapper

import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
import com.example.canastaapp.unit_of_measure.data.network.UnitOfMeasure

fun PaginatedResponse<UnitOfMeasure>.toDomain(): PaginatedResponse<UnitOfMeasureEntity> {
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
private fun UnitOfMeasure.toDomain(): UnitOfMeasureEntity {
    return UnitOfMeasureEntity(
        id = id.toLong(),
        name = name
    )
}
