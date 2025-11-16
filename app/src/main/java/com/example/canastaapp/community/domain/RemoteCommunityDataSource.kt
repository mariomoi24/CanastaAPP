package com.example.canastaapp.community.domain

import com.example.canastaapp.community.data.network.Community
import com.example.canastaapp.core.data.network.api.Endpoints
import com.example.canastaapp.core.data.network.constructUrl
import com.example.canastaapp.core.data.network.safeCall
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.core.domain.map
import io.ktor.client.HttpClient
import io.ktor.client.request.get

class RemoteCommunityDataSource(
    private val httpsClient: HttpClient,
) : CommunityDataSource {
    override suspend fun getAll(): Result<Community, NetworkError> {
        return safeCall<Community> {
            httpsClient.get(
                urlString = constructUrl(Endpoints.COMMUNITIES),
            )
        }.map { response ->
            response
        }
    }
}