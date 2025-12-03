package com.example.canastaapp.settings.domain

import com.example.canastaapp.core.data.network.model.StatusResponse
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result

interface SettingsDataSource {
    suspend fun checkStatus(ip: String, port: String): Result<StatusResponse, NetworkError>
}
