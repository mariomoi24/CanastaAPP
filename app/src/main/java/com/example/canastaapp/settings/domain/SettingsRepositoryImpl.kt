package com.example.canastaapp.settings.domain

import com.example.canastaapp.core.data.network.model.StatusResponse
import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import com.example.canastaapp.settings.data.database.SettingsDao
import com.example.canastaapp.settings.data.database.SettingsEntity
import kotlinx.coroutines.flow.Flow

class SettingsRepositoryImpl(
    private val dataSource: SettingsDataSource,
    private val settingsDao: SettingsDao
) : SettingsRepository {
    override suspend fun checkStatus(ip: String, port: String): Result<StatusResponse, NetworkError> {
        return dataSource.checkStatus(ip, port)
    }

    override suspend fun saveSettings(settings: SettingsEntity) {
        settingsDao.insert(settings)
    }

    override fun getSettings(): Flow<SettingsEntity?> {
        return settingsDao.getSettings()
    }
}
