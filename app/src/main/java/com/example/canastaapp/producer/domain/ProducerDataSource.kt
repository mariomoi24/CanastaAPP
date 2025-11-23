package com.example.canastaapp.producer.domain

import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.producer.data.network.Producer

interface ProducerDataSource {
    suspend fun getAll(): Result<List<Producer>, NetworkError>
}
