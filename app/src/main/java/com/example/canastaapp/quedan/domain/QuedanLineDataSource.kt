package com.example.canastaapp.quedan.domain

import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.quedan.data.network.QuedanLine

interface QuedanLineDataSource {
    suspend fun getAll(): Result<List<QuedanLine>, NetworkError>
}

