package com.example.canastaapp.quedan.domain

import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.quedan.data.network.Quedan


interface QuedanDataSource {
    suspend fun getAll(): Result<List<Quedan>, NetworkError>
}
