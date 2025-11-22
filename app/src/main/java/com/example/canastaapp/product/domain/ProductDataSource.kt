package com.example.canastaapp.product.domain

import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.product.data.network.Product
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.product.data.database.ProductEntity

/**
 * Contrato para la obtención de productos (Product)
 *
 * Define las operaciones de datos relacionadas con la entidad Product. Esta interfaz
 * está pensada para ser implementada por fuentes de datos remotas y/o locales.
 *
 * @created 2025-10-27
 * @modified 2025-11-20
 */
interface ProductDataSource {
    /**
     * Obtiene la lista de productos disponibles
     *
     * @return Result con la lista de [Product] en caso de éxito o un [NetworkError]
     * en caso de fallo
     *
     * @example
     * ```kotlin
     * val dataSource: ProductDataSource = RemoteProductDataSource(httpClient)
     * val result = dataSource.getAll()
     * when (result) {
     *     is Result.Success -> println("Found ${'$'}{result.data.size} products")
     *     is Result.Error -> println("Error: ${'$'}{result.error}")
     * }
     * ```
     */
    suspend fun getAll(token:String): Result<PaginatedResponse<ProductEntity>, NetworkError>
}
