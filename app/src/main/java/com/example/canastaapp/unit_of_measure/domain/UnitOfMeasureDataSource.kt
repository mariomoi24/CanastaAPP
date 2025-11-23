package com.example.canastaapp.unit_of_measure.domain

import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
import com.example.canastaapp.unit_of_measure.data.network.UnitOfMeasure

/**
 * Contrato para la obtención de unidades de medida (UnitOfMeasure)
 *
 * Define las operaciones de datos relacionadas con la entidad UnitOfMeasure. Esta interfaz
 * está pensada para ser implementada por fuentes de datos remotas y/o locales.
 *
 * @created 2025-10-27
 * @modified 2025-11-20
 */
interface UnitOfMeasureDataSource {
    /**
     * Obtiene la lista de unidades de medida disponibles
     *
     * @return Result con la lista de [UnitOfMeasure] en caso de éxito o un [NetworkError]
     * en caso de fallo
     *
     * @example
     * ```kotlin
     * val dataSource: UnitOfMeasureDataSource = RemoteUnitOfMeasureDataSource(httpClient)
     * val result = dataSource.getAll()
     * when (result) {
     *     is Result.Success -> println("Found ${'$'}{result.data.size} units")
     *     is Result.Error -> println("Error: ${'$'}{result.error}")
     * }
     * ```
     */
    suspend fun getAll(token:String): Result<PaginatedResponse<UnitOfMeasureEntity>, NetworkError>
}

