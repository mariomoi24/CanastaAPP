/**
 * Capa remota que consulta `product.template` con `_fields` para traer solo
 * los campos necesarios desde el backend.
 * @author Diego Rubi
 * @created 2025-11-22
 * @modified 2025-11-22
 */
package com.example.canastaapp.product.domain

import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.core.data.network.api.Endpoints
import com.example.canastaapp.core.data.network.constructUrl
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.product.data.database.ProductEntity
import com.example.canastaapp.product.data.network.Product
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.url
import io.ktor.http.HttpHeaders
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonPrimitive

/**
 * Implementación remota de `ProductDataSource` que utiliza `HttpClient` y `_fields`
 * para traer los productos concretos.
 */
class RemoteProductDataSource(
    private val httpsClient: HttpClient,
) : ProductDataSource {
    /**
     * Solicita productos filtrando por `_fields` y usando el `Bearer token` en la cabecera.
     * @param token Bearer token válido para la API
     * @return `Result` con la lista de `ProductEntity`
     * @throws NetworkError cuando `safeCall` detecta fallos de red o autenticación
     * @sample RemoteProductDataSource.getAllSample
     */
    override suspend fun getAll(token: String): Result<PaginatedResponse<ProductEntity>, NetworkError> {
        require(token.isNotBlank()) { "Bearer token inválido" }
        return safeCall<PaginatedResponse<Product>> {
            httpsClient.get {
                url(constructUrl(Endpoints.PRODUCTS + "?_fields=${Endpoints.Fields.PRODUCT_FIELDS}"))
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
            }
        }.map { response ->
            response.toDomain()
        }
    }
}

private fun PaginatedResponse<Product>.toDomain(): PaginatedResponse<ProductEntity> {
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

fun Product.toDomain(): ProductEntity {
    val uomId = uom_id.firstOrNull()?.jsonPrimitive?.intOrNull?.toLong() ?: 0L
    return ProductEntity(
        id = id.toLong(),
        name = name,
        uomId = uomId
    )
}
