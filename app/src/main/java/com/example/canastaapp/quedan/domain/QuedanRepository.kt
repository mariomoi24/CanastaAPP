package com.example.canastaapp.quedan.domain

import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.quedan.data.database.QuedanEntity
import kotlinx.coroutines.flow.Flow

interface QuedanRepository {
    fun getAll(): Flow<List<QuedanEntity>>
    suspend fun insert(quedanEntity: QuedanEntity): ResultDatabase<Long>
    suspend fun delete(quedanEntity: QuedanEntity): ResultDatabase<Unit>
    suspend fun update(quedanEntity: QuedanEntity): ResultDatabase<Unit>
    suspend fun syncQuedans(): com.example.canastaapp.core.domain.Result<Unit, SyncError>
}