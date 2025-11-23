package com.example.canastaapp.product.domain

import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.product.data.database.ProductEntity
import kotlinx.coroutines.flow.Flow


interface ProductRepository {
    suspend fun clearAndInsert(products: List<ProductEntity>): ResultDatabase<Unit>
    fun getAll(): Flow<List<ProductEntity>>
}
