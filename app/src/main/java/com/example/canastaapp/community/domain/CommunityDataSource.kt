package com.example.canastaapp.community.domain

import com.example.canastaapp.community.data.database.CommunityEntity
import com.example.canastaapp.community.data.network.Community
import com.example.canastaapp.core.data.network.PaginatedResponse
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result

interface CommunityDataSource {
    suspend fun getAll(token: String): Result< PaginatedResponse<CommunityEntity>, NetworkError>
}