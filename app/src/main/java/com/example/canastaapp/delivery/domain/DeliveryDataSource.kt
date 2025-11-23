package com.example.canastaapp.delivery.domain

import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.delivery.data.network.Delivery

interface DeliveryDataSource {
    suspend fun getAll(): Result<List<Delivery>, NetworkError>
}

