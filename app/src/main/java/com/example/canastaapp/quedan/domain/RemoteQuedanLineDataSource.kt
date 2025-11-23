package com.example.canastaapp.quedan.domain

import com.example.canastaapp.core.data.network.Endpoints
import com.example.canastaapp.core.data.network.constructUrl
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.quedan.data.network.QuedanLine
import io.ktor.client.HttpClient
import io.ktor.client.request.get


class RemoteQuedanLineDataSource(
    private val httpsClient: HttpClient,
) : QuedanLineDataSource {
    override suspend fun getAll(): Result<List<QuedanLine>, NetworkError> {
        return safeCall<List<QuedanLine>> {
            httpsClient.get(
                urlString = constructUrl(Endpoints.QUEDAN_LINE),
            )
        }.map { response ->
            response
        }
    }
}

