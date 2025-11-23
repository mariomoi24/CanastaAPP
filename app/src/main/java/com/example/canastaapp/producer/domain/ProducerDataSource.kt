package com.example.canastaapp.producer.domain

import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.producer.data.network.Producer

/**
 * Contrato para la obtención de productores (Producer)
 *
 * Define las operaciones de datos relacionadas con la entidad Producer. Esta interfaz
 * está pensada para ser implementada por fuentes de datos remotas y/o locales.
 *
 * @created 2025-10-27
 * @modified 2025-11-20
 */
interface ProducerDataSource {
    /**
     * Obtiene la lista de productores disponibles
     *
     * @return Result con la lista de [Producer] en caso de éxito o un [NetworkError]
     * en caso de fallo
     *
     * @example
     * ```kotlin
     * val dataSource: ProducerDataSource = RemoteProducerDataSource(httpClient)
     * val result = dataSource.getAll()
     * when (result) {
     *     is Result.Success -> println("Found ${'$'}{result.data.size} producers")
     *     is Result.Error -> println("Error: ${'$'}{result.error}")
     * }
     * ```
     */
    suspend fun getAll(): Result<List<Producer>, NetworkError>
}
