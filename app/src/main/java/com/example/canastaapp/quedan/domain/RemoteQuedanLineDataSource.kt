package com.example.canastaapp.quedan.domain

import com.example.canastaapp.core.data.network.Endpoints
import com.example.canastaapp.core.data.network.UrlProvider
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import com.example.canastaapp.quedan.data.network.QuedanLine
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.header

import io.ktor.http.contentType
import com.example.canastaapp.quedan.data.network.QuedanLineRequest
import com.example.canastaapp.quedan.data.network.QuedanResponse


class RemoteQuedanLineDataSource(
    private val httpsClient: HttpClient,
    private val urlProvider: UrlProvider
) : QuedanLineDataSource {
    override suspend fun getAll(): Result<List<QuedanLine>, NetworkError> {
        return safeCall<List<QuedanLine>> {
            httpsClient.get(
                urlString = urlProvider.constructUrl(Endpoints.QUEDAN_LINE),
            )
        }.map { response ->
            response
        }
    }

    override suspend fun create(line: QuedanLineRequest, token: String): Result<QuedanResponse, NetworkError> {
        return safeCall<QuedanResponse> {
            httpsClient.post(
                urlString = urlProvider.constructUrl(Endpoints.QUEDAN_LINE)
            ) {
                header(Endpoints.AUTH_HEADER, Endpoints.BEARER + token)
                setBody(line)
                contentType(io.ktor.http.ContentType.Application.Json)
            }
        }
    }
}
