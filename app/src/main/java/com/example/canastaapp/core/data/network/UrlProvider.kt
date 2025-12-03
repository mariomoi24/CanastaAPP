package com.example.canastaapp.core.data.network

import com.example.canastaapp.BuildConfig
import com.example.canastaapp.settings.domain.SettingsRepository
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.runBlocking

class UrlProvider(private val settingsRepository: SettingsRepository) {
    fun constructUrl(url: String): String {
        val settings = runBlocking { settingsRepository.getSettings().firstOrNull() }
        val baseUrl = if (settings != null && settings.ip.isNotEmpty()) {
            "http://${settings.ip}:${settings.port}"
        } else {
            BuildConfig.BASE_URL
        }

        return when {
            url.contains(baseUrl) -> url
            url.startsWith("/") -> baseUrl + url
            else -> "$baseUrl/$url"
        }
    }
}
