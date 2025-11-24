package com.example.canastaapp.community.domain

import com.example.canastaapp.community.data.database.CommunityEntity
import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
import kotlinx.coroutines.flow.Flow

interface CommunityRepository {
    suspend fun clearAndInsert(products: List<CommunityEntity>): ResultDatabase<Unit>
    fun getAll(): Flow<List<CommunityEntity>>
}
