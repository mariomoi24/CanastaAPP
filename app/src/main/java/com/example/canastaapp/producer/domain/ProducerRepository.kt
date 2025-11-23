package com.example.canastaapp.producer.domain

import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.producer.data.database.ProducerEntity
import kotlinx.coroutines.flow.Flow

interface ProducerRepository {
    suspend fun clearAndInsert(products: List<ProducerEntity>): ResultDatabase<Unit>
    fun getAll(): Flow<List<ProducerEntity>>
}
