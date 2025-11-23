package com.example.canastaapp.quedan.domain

import com.example.canastaapp.core.data.network.api.Endpoints
import com.example.canastaapp.core.data.network.constructUrl
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.quedan.data.network.QuedanLine
import io.ktor.client.HttpClient
import io.ktor.client.request.get

/**
 * Implementación remota de QuedanLineDataSource que obtiene las quedan lines desde la API
 *
 * Utiliza `safeCall` y `constructUrl` para realizar la petición de forma segura y
 * mapear el resultado al tipo de dominio esperado.
 *
 * @created 2025-10-27
 * @modified 2025-11-20
 *
 * @example
 * ```kotlin
 * val remote = RemoteQuedanLineDataSource(httpClient)
 * val result = remote.getAll()
 * when (result) {
 *   is Result.Success -> println("${'$'}{result.data.size} quedan lines fetched")
 *   is Result.Error -> println("Fetch error: ${'$'}{result.error}")
 * }
 * ```
 */
class RemoteQuedanLineDataSource(
    private val httpsClient: HttpClient,
) : QuedanLineDataSource {
    override suspend fun getAll(): Result<List<QuedanLine>, NetworkError> {
        return safeCall<List<QuedanLine>> {
            httpsClient.get(
                urlString = constructUrl(Endpoints.QUEDAN_LINE),
            )
        }.map { response ->
            response
        }
    }
}

