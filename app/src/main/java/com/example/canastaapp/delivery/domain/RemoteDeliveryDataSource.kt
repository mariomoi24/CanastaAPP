package com.example.canastaapp.delivery.domain

import com.example.canastaapp.core.data.network.Endpoints
import com.example.canastaapp.core.data.network.constructUrl
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.delivery.data.network.Delivery
import io.ktor.client.HttpClient
import io.ktor.client.request.get

class RemoteDeliveryDataSource(
    private val httpsClient: HttpClient,
) : DeliveryDataSource {
    override suspend fun getAll(): Result<List<Delivery>, NetworkError> {
        return safeCall<List<Delivery>> {
            httpsClient.get(
                urlString = constructUrl(Endpoints.DELIVERIES + "?fields=${Endpoints.Fields.DELIVERY_FIELDS}"),
            )
        }.map { response ->
            response
        }
    }
}

