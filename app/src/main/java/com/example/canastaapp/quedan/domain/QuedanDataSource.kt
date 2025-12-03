package com.example.canastaapp.quedan.domain

import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.quedan.data.network.Quedan


import com.example.canastaapp.quedan.data.network.QuedanRequest
import com.example.canastaapp.quedan.data.network.QuedanResponse
import com.example.canastaapp.quedan.data.network.QuedanValidationResponse

interface QuedanDataSource {
    suspend fun getAll(): Result<List<Quedan>, NetworkError>
    suspend fun validateNumbers(numbers: List<String>, token: String): Result<QuedanValidationResponse, NetworkError>
    suspend fun create(quedan: QuedanRequest, token: String): Result<QuedanResponse, NetworkError>
}
