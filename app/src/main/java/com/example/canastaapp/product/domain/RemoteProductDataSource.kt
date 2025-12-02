package com.example.canastaapp.product.domain

import com.example.canastaapp.core.data.network.Endpoints
import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.core.data.network.constructUrl
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.product.data.database.ProductEntity
import com.example.canastaapp.product.data.network.Product
import com.example.canastaapp.product.domain.mapper.toDomain
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.url
import io.ktor.http.HttpHeaders

class RemoteProductDataSource(
    private val httpsClient: HttpClient,
) : ProductDataSource {
    override suspend fun getAll(token: String): Result<PaginatedResponse<ProductEntity>, NetworkError> {
        require(token.isNotBlank()) { "Bearer token inválido" }
        return safeCall<PaginatedResponse<Product>> {
            httpsClient.get {
                url(constructUrl(Endpoints.PRODUCTS + "?_fields=${Endpoints.Fields.PRODUCT_FIELDS}"))
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
            }
        }.map { response ->
            response.toDomain()
        }
    }
}
