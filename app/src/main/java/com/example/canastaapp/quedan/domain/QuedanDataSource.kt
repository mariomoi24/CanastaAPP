package com.example.canastaapp.quedan.domain

import com.example.canastaapp.quedan.data.network.Quedan
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result

/**
 * Contrato para la obtención de quedan (Quedan)
 *
 * Define las operaciones de datos relacionadas con la entidad Quedan. Esta interfaz
 * está pensada para ser implementada por fuentes de datos remotas y/o locales.
 *
 * @created 2025-10-27
 * @modified 2025-11-20
 */
interface QuedanDataSource {
    /**
     * Obtiene la lista de quedan disponibles
     *
     * @return Result con la lista de [Quedan] en caso de éxito o un [NetworkError]
     * en caso de fallo
     *
     * @example
     * ```kotlin
     * val dataSource: QuedanDataSource = RemoteQuedanDataSource(httpClient)
     * val result = dataSource.getAll()
     * when (result) {
     *     is Result.Success -> println("Found ${'$'}{result.data.size} quedan")
     *     is Result.Error -> println("Error: ${'$'}{result.error}")
     * }
     * ```
     */
    suspend fun getAll(): Result<List<Quedan>, NetworkError>
}
