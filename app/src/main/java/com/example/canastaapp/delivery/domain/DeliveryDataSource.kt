package com.example.canastaapp.delivery.domain

import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.delivery.data.database.DeliveryEntity
import com.example.canastaapp.delivery.data.network.Delivery

interface DeliveryDataSource {
    suspend fun getAll(token: String): Result<PaginatedResponse<DeliveryEntity>, NetworkError>
}

