package com.example.canastaapp.delivery.domain

import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.delivery.data.network.Delivery

/**
 * Contrato para la obtención de las entregas (Delivery)
 *
 * Define las operaciones de datos relacionadas con la entidad Delivery. Esta interfaz
 * está pensada para ser implementada por fuentes de datos remotas y/o locales.
 *
 * @created 2025-10-27
 * @modified 2025-11-20
 */
interface DeliveryDataSource {
    /**
     * Obtiene la lista de entregas disponibles
     *
     * @return Result con la lista de [Delivery] en caso de éxito o un [NetworkError]
     * en caso de fallo
     *
     * @example
     * ```kotlin
     * val dataSource: DeliveryDataSource = RemoteDeliveryDataSource(httpClient)
     * val result = dataSource.getAll()
     * when (result) {
     *     is Result.Success -> println("Found ${'$'}{result.data.size} deliveries")
     *     is Result.Error -> println("Error: ${'$'}{result.error}")
     * }
     * ```
     */
    suspend fun getAll(): Result<List<Delivery>, NetworkError>
}

