package com.example.canastaapp.producer.domain

import com.example.canastaapp.producer.data.network.Producer
import com.example.canastaapp.producer.domain.ProducerDataSource
import com.example.canastaapp.core.data.network.api.Endpoints
import com.example.canastaapp.core.data.network.constructUrl
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import io.ktor.client.HttpClient
import io.ktor.client.request.get

/**
 * Implementación remota de ProducerDataSource que obtiene los productores desde la API
 *
 * Utiliza `safeCall` y `constructUrl` para realizar la petición de forma segura y
 * mapear el resultado al tipo de dominio esperado.
 *
 * @created 2025-10-27
 * @modified 2025-11-20
 *
 * @example
 * ```kotlin
 * val remote = RemoteProducerDataSource(httpClient)
 * val result = remote.getAll()
 * when (result) {
 *   is Result.Success -> println("${'$'}{result.data.size} producers fetched")
 *   is Result.Error -> println("Fetch error: ${'$'}{result.error}")
 * }
 * ```
 */
class RemoteProducerDataSource(
    private val httpsClient: HttpClient,
) : ProducerDataSource {
    override suspend fun getAll(): Result<List<Producer>, NetworkError> {
        return safeCall<List<Producer>> {
            httpsClient.get(
                urlString = constructUrl(Endpoints.PRODUCERS + "?fields=${Endpoints.Fields.PRODUCER_FIELDS}"),
            )
        }.map { response ->
            response
        }
    }
}
