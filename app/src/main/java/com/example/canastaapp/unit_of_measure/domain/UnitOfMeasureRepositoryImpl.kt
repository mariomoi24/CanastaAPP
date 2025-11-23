package com.example.canastaapp.unit_of_measure.domain

import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureDao
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
import kotlinx.coroutines.flow.Flow

/**
 * Implementación que asegura que la tabla de productos se reemplace por completo.
 *
 * @created 2025-11-22
 * @modified 2025-11-22
 */
class UnitOfMeasureRepositoryImpl(
    private val unitOfMeasureDao: UnitOfMeasureDao,
) : UnitOfMeasureRepository {

    override suspend fun clearAndInsert(list: List<UnitOfMeasureEntity>): ResultDatabase<Unit> {
        require(list.all { it.id > 0 }) { "Los productos deben tener ID mayor a cero" }

        return try {
            unitOfMeasureDao.clearAll()
            if (list.isNotEmpty()) unitOfMeasureDao.insertAll(list)
            ResultDatabase.Success(Unit)
        } catch (cause: Exception) {
            ResultDatabase.Error(cause)
        }
    }

    override fun getAll(): Flow<List<UnitOfMeasureEntity>> {
        return unitOfMeasureDao.getAll()
    }
}