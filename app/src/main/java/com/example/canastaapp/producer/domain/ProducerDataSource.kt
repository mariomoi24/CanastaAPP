package com.example.canastaapp.producer.domain

import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.producer.data.database.ProducerEntity

interface ProducerDataSource {
    suspend fun getAll(token: String): Result<PaginatedResponse<ProducerEntity>, NetworkError>
}
