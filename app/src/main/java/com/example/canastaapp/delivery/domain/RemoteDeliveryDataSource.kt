package com.example.canastaapp.delivery.domain

import com.example.canastaapp.core.data.network.api.Endpoints
import com.example.canastaapp.core.data.network.constructUrl
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.delivery.data.network.Delivery
import io.ktor.client.HttpClient
import io.ktor.client.request.get

/**
 * Implementación remota de [DeliveryDataSource] que obtiene las entregas desde la API
 *
 * Utiliza `safeCall` y `constructUrl` para realizar la petición de forma segura y
 * mapear el resultado al tipo de dominio esperado.
 *
 * @created 2025-10-27
 * @modified 2025-11-20
 *
 * @example
 * ```kotlin
 * val remote = RemoteDeliveryDataSource(httpClient)
 * val result = remote.getAll()
 * when (result) {
 *   is Result.Success -> println("${'$'}{result.data.size} deliveries fetched")
 *   is Result.Error -> println("Fetch error: ${'$'}{result.error}")
 * }
 * ```
 */
class RemoteDeliveryDataSource(
    private val httpsClient: HttpClient,
) : DeliveryDataSource {
    override suspend fun getAll(): Result<List<Delivery>, NetworkError> {
        return safeCall<List<Delivery>> {
            httpsClient.get(
                urlString = constructUrl(Endpoints.DELIVERIES + "?fields=${Endpoints.Fields.DELIVERY_FIELDS}"),
            )
        }.map { response ->
            response
        }
    }
}

