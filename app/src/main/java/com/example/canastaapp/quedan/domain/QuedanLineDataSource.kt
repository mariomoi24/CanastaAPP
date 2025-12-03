package com.example.canastaapp.quedan.domain

import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.quedan.data.network.QuedanLine

import com.example.canastaapp.quedan.data.network.QuedanLineRequest
import com.example.canastaapp.quedan.data.network.QuedanResponse

interface QuedanLineDataSource {
    suspend fun getAll(): Result<List<QuedanLine>, NetworkError>
    suspend fun create(line: QuedanLineRequest, token: String): Result<QuedanResponse, NetworkError>
}

