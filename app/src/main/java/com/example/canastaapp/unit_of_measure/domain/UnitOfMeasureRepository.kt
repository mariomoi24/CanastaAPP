package com.example.canastaapp.unit_of_measure.domain

import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
import kotlinx.coroutines.flow.Flow

interface UnitOfMeasureRepository {
    suspend fun clearAndInsert(products: List<UnitOfMeasureEntity>): ResultDatabase<Unit>
    fun getAll(): Flow<List<UnitOfMeasureEntity>>
}
