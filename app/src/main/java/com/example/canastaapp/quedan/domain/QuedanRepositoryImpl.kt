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

    override suspend fun delete(entity: QuedanEntity): ResultDatabase<Unit> {
        return try {
            dao.delete(entity)
            ResultDatabase.Success(Unit)
        } catch (e: Exception) {
            ResultDatabase.Error(e)
        }
    }

    override suspend fun update(entity: QuedanEntity): ResultDatabase<Unit> {
        return try {
            dao.update(entity)
            ResultDatabase.Success(Unit)
        } catch (e: Exception) {
            ResultDatabase.Error(e)
        }
    }
}