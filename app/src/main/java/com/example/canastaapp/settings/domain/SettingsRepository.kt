package com.example.canastaapp.settings.domain

import com.example.canastaapp.core.data.network.model.StatusResponse
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.settings.data.database.SettingsEntity
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    suspend fun checkStatus(ip: String, port: String): Result<StatusResponse, NetworkError>
    suspend fun saveSettings(settings: SettingsEntity)
    fun getSettings(): Flow<SettingsEntity?>
}
