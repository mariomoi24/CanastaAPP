package com.example.canastaapp.unit_of_measure.domain

import com.example.canastaapp.core.data.network.api.Endpoints
import com.example.canastaapp.core.data.network.constructUrl
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.unit_of_measure.data.network.UnitOfMeasure
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.url
import io.ktor.http.HttpHeaders

/**
 * Implementación remota de UnitOfMeasureDataSource que obtiene las unidades desde la API
 *
 * Utiliza `safeCall` y `constructUrl` para realizar la petición de forma segura y
 * mapear el resultado al tipo de dominio esperado.
 *
 * @created 2025-10-27
 * @modified 2025-11-20
 *
 * @example
 * ```kotlin
 * val remote = RemoteUnitOfMeasureDataSource(httpClient)
 * val result = remote.getAll()
 * when (result) {
 *   is Result.Success -> println("${'$'}{result.data.size} units fetched")
 *   is Result.Error -> println("Fetch error: ${'$'}{result.error}")
 * }
 * ```
 */
class RemoteUnitOfMeasureDataSource(
    private val httpsClient: HttpClient,
) : UnitOfMeasureDataSource {
    override suspend fun getAll(token:String): Result<List<UnitOfMeasure>, NetworkError> {
        require(token.isNotBlank()) { "Bearer token inválido" }

        return safeCall<List<UnitOfMeasure>> {
            httpsClient.get{
                url( constructUrl(Endpoints.UNITS_OF_MEASURE + "?fields=${Endpoints.Fields.UOM_FIELDS}"))
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
            }
        }.map { response ->
            response
        }
    }
}

