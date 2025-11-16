package com.example.canastaapp.community.domain

import com.example.canastaapp.community.data.network.Community
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result

interface CommunityDataSource {
    suspend fun getAll(): Result<Community, NetworkError>
}