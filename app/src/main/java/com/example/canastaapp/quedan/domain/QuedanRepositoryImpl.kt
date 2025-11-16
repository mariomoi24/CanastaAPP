package com.example.canastaapp.quedan.domain

import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.quedan.data.database.QuedanDao
import com.example.canastaapp.quedan.data.database.QuedanEntity
import kotlinx.coroutines.flow.Flow

class QuedanRepositoryImpl(
    private val dao: QuedanDao
): QuedanRepository {
    override fun getAll(): Flow<List<QuedanEntity>> = dao.getAll()
    override suspend fun insert(entity: QuedanEntity): ResultDatabase<Long> {
        return try {
            val id = dao.insert(entity)
            ResultDatabase.Success(id)
        } catch (e: Exception) {
            ResultDatabase.Error(e)
        }
    }
}