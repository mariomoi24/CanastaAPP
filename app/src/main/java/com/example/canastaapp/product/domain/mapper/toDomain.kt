package com.example.canastaapp.product.domain.mapper

import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.product.data.database.ProductEntity
import com.example.canastaapp.product.data.network.Product
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonPrimitive

fun PaginatedResponse<Product>.toDomain(): PaginatedResponse<ProductEntity> {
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

private fun Product.toDomain(): ProductEntity {
    val uomId = uom_id.firstOrNull()?.jsonPrimitive?.intOrNull?.toLong() ?: 0L
    return ProductEntity(
        id = id.toLong(),
        name = name,
        uomId = uomId
    )
}