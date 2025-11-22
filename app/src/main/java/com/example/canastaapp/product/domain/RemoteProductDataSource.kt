package com.example.canastaapp.product.domain

import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.product.data.network.Product
import com.example.canastaapp.core.data.network.api.Endpoints
import com.example.canastaapp.core.data.network.constructUrl
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import io.ktor.client.HttpClient
import io.ktor.client.request.get

/**
 * Implementación remota de ProductDataSource que obtiene los productos desde la API
 *
 * Utiliza `safeCall` y `constructUrl` para realizar la petición de forma segura y
 * mapear el resultado al tipo de dominio esperado.
 *
 * @created 2025-10-27
 * @modified 2025-11-20
 *
 * @example
 * ```kotlin
 * val remote = RemoteProductDataSource(httpClient)
 * val result = remote.getAll()
 * when (result) {
 *   is Result.Success -> println("${'$'}{result.data.size} products fetched")
 *   is Result.Error -> println("Fetch error: ${'$'}{result.error}")
 * }
 * ```
 */
class RemoteProductDataSource(
    private val httpsClient: HttpClient,
) : ProductDataSource {
    override suspend fun getAll(): Result<PaginatedResponse<Product>, NetworkError> {
        return safeCall<PaginatedResponse<Product>> {
            httpsClient.get(
                urlString = constructUrl(Endpoints.PRODUCTS + "?fields=${Endpoints.Fields.PRODUCT_FIELDS}"),
            )
        }.map { response ->
            response
        }
    }
}
