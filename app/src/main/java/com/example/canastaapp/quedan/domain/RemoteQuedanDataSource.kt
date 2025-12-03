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
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.header

import io.ktor.http.contentType
import com.example.canastaapp.quedan.data.network.QuedanRequest
import com.example.canastaapp.quedan.data.network.QuedanResponse
import com.example.canastaapp.quedan.data.network.QuedanValidationResponse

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
    override suspend fun validateNumbers(numbers: List<String>, token: String): Result<QuedanValidationResponse, NetworkError> {
        val numbersParam = numbers.joinToString(",")
        return safeCall<QuedanValidationResponse> {
            httpsClient.get(
                urlString = urlProvider.constructUrl(Endpoints.QUEDAN_VALIDATION_NUMBER + "=" + numbersParam)
            ) {
                header(Endpoints.AUTH_HEADER, Endpoints.BEARER + token)
            }
        }
    }

    override suspend fun create(quedan: QuedanRequest, token: String): Result<QuedanResponse, NetworkError> {
        return safeCall<QuedanResponse> {
            httpsClient.post(
                urlString = urlProvider.constructUrl(Endpoints.QUEDAN)
            ) {
                header(Endpoints.AUTH_HEADER, Endpoints.BEARER + token)
                setBody(quedan)
                contentType(io.ktor.http.ContentType.Application.Json)
            }
        }
    }
}
