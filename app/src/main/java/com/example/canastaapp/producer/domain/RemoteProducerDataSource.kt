package com.example.canastaapp.producer.domain

import com.example.canastaapp.core.data.network.Endpoints
import com.example.canastaapp.core.data.network.constructUrl
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.producer.data.network.Producer
import io.ktor.client.HttpClient
import io.ktor.client.request.get

class RemoteProducerDataSource(
    private val httpsClient: HttpClient,
) : ProducerDataSource {
    override suspend fun getAll(): Result<List<Producer>, NetworkError> {
        return safeCall<List<Producer>> {
            httpsClient.get(
                urlString = constructUrl(Endpoints.PRODUCERS + "?fields=${Endpoints.Fields.PRODUCER_FIELDS}"),
            )
        }.map { response ->
            response
        }
    }
}
