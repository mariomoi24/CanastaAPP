package com.example.canastaapp.producer.domain

import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.product.data.database.ProductDao
import com.example.canastaapp.product.data.database.ProductEntity
import com.example.canastaapp.product.domain.ProductRepository
import kotlinx.coroutines.flow.Flow

/**
 * Implementación que asegura que la tabla de productos se reemplace por completo.
 *
 * @created 2025-11-22
 * @modified 2025-11-22
 */
class ProducerRepositoryImpl(
    private val productDao: ProductDao,
) : ProductRepository {

    override suspend fun clearAndInsert(products: List<ProductEntity>): ResultDatabase<Unit> {
        require(products.all { it.id > 0 }) { "Los productos deben tener ID mayor a cero" }

        return try {
            productDao.clearAll()
            if (products.isNotEmpty()) productDao.insertAll(products)
            ResultDatabase.Success(Unit)
        } catch (cause: Exception) {
            ResultDatabase.Error(cause)
        }
    }

    override fun getAll(): Flow<List<ProductEntity>> {
        return productDao.getAll()
    }
}