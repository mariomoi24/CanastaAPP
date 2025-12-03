package com.example.canastaapp.quedan.domain

import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.quedan.data.database.QuedanLineEntity

interface QuedanLineRepository {
    suspend fun insertAll(lines: List<QuedanLineEntity>): ResultDatabase<Unit>
    suspend fun deleteByQuedanId(quedanId: Long): ResultDatabase<Unit>
    suspend fun getByQuedanId(quedanId: Long): ResultDatabase<List<QuedanLineEntity>>
}
