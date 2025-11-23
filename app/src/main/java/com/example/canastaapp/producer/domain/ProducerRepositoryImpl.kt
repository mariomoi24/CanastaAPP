package com.example.canastaapp.producer.domain

import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.producer.data.database.ProducerDao
import com.example.canastaapp.producer.data.database.ProducerEntity
import com.example.canastaapp.product.data.database.ProductDao
import com.example.canastaapp.product.data.database.ProductEntity
import com.example.canastaapp.product.domain.ProductRepository
import kotlinx.coroutines.flow.Flow

class ProducerRepositoryImpl(
    private val producerDao: ProducerDao,
) : ProducerRepository {

    override suspend fun clearAndInsert(products: List<ProducerEntity>): ResultDatabase<Unit> {
        require(products.all { it.id > 0 }) { "Los productos deben tener ID mayor a cero" }

        return try {
            producerDao.clearAll()
            if (products.isNotEmpty()) producerDao.insertAll(products)
            ResultDatabase.Success(Unit)
        } catch (cause: Exception) {
            ResultDatabase.Error(cause)
        }
    }

    override fun getAll(): Flow<List<ProducerEntity>> {
        return producerDao.getAll()
    }
}