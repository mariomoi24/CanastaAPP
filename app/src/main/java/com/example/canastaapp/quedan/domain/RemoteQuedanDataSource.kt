package com.example.canastaapp.quedan.domain

import com.example.canastaapp.core.data.network.Endpoints
import com.example.canastaapp.core.data.network.UrlProvider
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.quedan.data.network.Quedan
import io.ktor.client.HttpClient
import io.ktor.client.request.get

class RemoteQuedanDataSource(
    private val httpsClient: HttpClient,
    private val urlProvider: UrlProvider
) : QuedanDataSource {
    override suspend fun getAll(): Result<List<Quedan>, NetworkError> {
        return safeCall<List<Quedan>> {
            httpsClient.get(
                urlString = urlProvider.constructUrl(Endpoints.QUEDAN),
            )
        }.map { response ->
            response
        }
    }
}
