package com.example.canastaapp.unit_of_measure.domain

import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.product.data.database.ProductEntity
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
import kotlinx.coroutines.flow.Flow

/**
 * Repositorio especializado en reemplazar los productos almacenados.
 *
 * Controla la limpieza previa y la inserción en bloque para mantener la tabla sincronizada.
 *
 * @created 2025-11-22
 * @modified 2025-11-22
 */
interface UnitOfMeasureRepository {

    /**
     * Elimina todos los productos y vuelve a cargar los nuevos proporcionados.
     *
     * @param products Lista de [ProductEntity] que reemplazarán el contenido existente.
     * @return [ResultDatabase.Success] con `Unit` si la operación fue completada o [ResultDatabase.Error] con la excepción capturada.
     * @sample UnitOfMeasureRepository.Sample.replaceAll(exampleRepository = this)
     * @throws IllegalArgumentException Si alguno de los productos no tiene un identificador válido (> 0).
     */
    suspend fun clearAndInsert(products: List<UnitOfMeasureEntity>): ResultDatabase<Unit>
    fun getAll(): Flow<List<UnitOfMeasureEntity>>
}
