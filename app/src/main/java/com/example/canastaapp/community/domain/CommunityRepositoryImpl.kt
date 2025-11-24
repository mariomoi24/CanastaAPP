package com.example.canastaapp.community.domain

import com.example.canastaapp.community.data.database.CommunityDao
import com.example.canastaapp.community.data.database.CommunityEntity
import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureDao
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
import kotlinx.coroutines.flow.Flow

class CommunityRepositoryImpl(
    private val communityDao: CommunityDao,
) : CommunityRepository {

    override suspend fun clearAndInsert(list: List<CommunityEntity>): ResultDatabase<Unit> {
        require(list.all { it.id > 0 }) { "Los productos deben tener ID mayor a cero" }

        return try {
            communityDao.clearAll()
            if (list.isNotEmpty()) communityDao.insertAll(list)
            ResultDatabase.Success(Unit)
        } catch (cause: Exception) {
            ResultDatabase.Error(cause)
        }
    }

    override fun getAll(): Flow<List<CommunityEntity>> {
        return communityDao.getAll()
    }
}