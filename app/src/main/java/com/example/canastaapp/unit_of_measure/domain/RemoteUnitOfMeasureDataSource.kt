package com.example.canastaapp.unit_of_measure.domain

import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.core.data.network.api.Endpoints
import com.example.canastaapp.core.data.network.constructUrl
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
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
 * @modified 2025-11-23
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
    override suspend fun getAll(token:String): Result<PaginatedResponse<UnitOfMeasureEntity>, NetworkError> {
        require(token.isNotBlank()) { "Bearer token inválido" }

        return safeCall<PaginatedResponse<UnitOfMeasure>> {
            httpsClient.get{
                url( constructUrl(Endpoints.UNITS_OF_MEASURE + "?fields=${Endpoints.Fields.UOM_FIELDS}"))
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
            }
        }.map { response ->
            response.toDomain()
        }
    }
}

/**
 * Mapea una respuesta paginada de UnitOfMeasure DTO a una respuesta paginada de UnitOfMeasureEntity de dominio
 * @param PaginatedResponse<UnitOfMeasure> Respuesta paginada del API
 * @return PaginatedResponse<UnitOfMeasureEntity> Respuesta paginada de dominio
 * @created 2025-11-23
 * @modified 2025-11-23
 */
private fun PaginatedResponse<UnitOfMeasure>.toDomain(): PaginatedResponse<UnitOfMeasureEntity> {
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

/**
 * Mapea un UnitOfMeasure DTO a UnitOfMeasureEntity de dominio
 * @param UnitOfMeasure DTO del API
 * @return UnitOfMeasureEntity Entidad de dominio
 * @created 2025-11-23
 * @modified 2025-11-23
 */
fun UnitOfMeasure.toDomain(): UnitOfMeasureEntity {
    return UnitOfMeasureEntity(
        id = id.toLong(),
        name = name
    )
}

