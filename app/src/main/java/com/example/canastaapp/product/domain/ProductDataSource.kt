package com.example.canastaapp.product.domain

import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.product.data.database.ProductEntity

interface ProductDataSource {
    suspend fun getAll(token:String): Result<PaginatedResponse<ProductEntity>, NetworkError>
}
