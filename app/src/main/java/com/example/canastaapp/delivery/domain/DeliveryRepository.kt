package com.example.canastaapp.delivery.domain

import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.delivery.data.database.DeliveryEntity
import com.example.canastaapp.delivery.data.network.Delivery
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
import kotlinx.coroutines.flow.Flow

interface DeliveryRepository {
    suspend fun clearAndInsert(products: List<DeliveryEntity>): ResultDatabase<Unit>
    fun getAll(): Flow<List<DeliveryEntity>>
}
