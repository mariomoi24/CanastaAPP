package com.example.canastaapp.delivery.domain

import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.delivery.data.database.DeliveryDao
import com.example.canastaapp.delivery.data.database.DeliveryEntity
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureDao
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
import kotlinx.coroutines.flow.Flow

class DeliveryRepositoryImpl(
    private val deliveryDao: DeliveryDao
) : DeliveryRepository {

    override suspend fun clearAndInsert(list: List<DeliveryEntity>): ResultDatabase<Unit> {
        require(list.all { it.id > 0 }) { "Los productos deben tener ID mayor a cero" }

        return try {
            deliveryDao.clearAll()
            if (list.isNotEmpty()) deliveryDao.insertAll(list)
            ResultDatabase.Success(Unit)
        } catch (cause: Exception) {
            ResultDatabase.Error(cause)
        }
    }

    override fun getAll(): Flow<List<DeliveryEntity>> {
        return deliveryDao.getAll()
    }
}