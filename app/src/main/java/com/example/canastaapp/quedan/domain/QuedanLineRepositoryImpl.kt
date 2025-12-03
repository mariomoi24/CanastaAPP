package com.example.canastaapp.quedan.domain

import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.quedan.data.database.QuedanLineDao
import com.example.canastaapp.quedan.data.database.QuedanLineEntity

class QuedanLineRepositoryImpl(
    private val dao: QuedanLineDao
) : QuedanLineRepository {
    override suspend fun insertAll(lines: List<QuedanLineEntity>): ResultDatabase<Unit> {
        return try {
            dao.insertAll(lines)
            ResultDatabase.Success(Unit)
        } catch (e: Exception) {
            ResultDatabase.Error(e)
        }
    }

    override suspend fun deleteByQuedanId(quedanId: Long): ResultDatabase<Unit> {
        return try {
            dao.deleteByQuedanId(quedanId)
            ResultDatabase.Success(Unit)
        } catch (e: Exception) {
            ResultDatabase.Error(e)
        }
    }

    override suspend fun getByQuedanId(quedanId: Long): ResultDatabase<List<QuedanLineEntity>> {
        return try {
            val lines = dao.getByQuedanId(quedanId)
            ResultDatabase.Success(lines)
        } catch (e: Exception) {
            ResultDatabase.Error(e)
        }
    }
}
