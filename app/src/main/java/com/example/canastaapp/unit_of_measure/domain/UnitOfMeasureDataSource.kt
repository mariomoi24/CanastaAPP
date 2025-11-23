package com.example.canastaapp.unit_of_measure.domain

import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity


interface UnitOfMeasureDataSource {
    suspend fun getAll(token:String): Result<PaginatedResponse<UnitOfMeasureEntity>, NetworkError>
}

