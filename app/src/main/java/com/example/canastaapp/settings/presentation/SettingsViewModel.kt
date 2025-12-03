package com.example.canastaapp.settings.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.core.domain.onSuccess
import com.example.canastaapp.core.domain.onError
import com.example.canastaapp.settings.domain.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SettingsUiState(
    val isLoading: Boolean = false,
    val connectionStatus: ConnectionStatus = ConnectionStatus.Idle,
    val databaseName: String = "",
    val ip: String = "",
    val port: String = "",
    val errorMessage: String? = null
)

sealed class ConnectionStatus {
    object Idle : ConnectionStatus()
    object Success : ConnectionStatus()
    object Error : ConnectionStatus()
}

class SettingsViewModel(
    private val repository: SettingsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        loadSettings()
    }

    private fun loadSettings() {
        viewModelScope.launch {
            repository.getSettings().collect { settings ->
                if (settings != null) {
                    _uiState.update { 
                        it.copy(
                            ip = settings.ip,
                            port = settings.port,
                            databaseName = settings.databaseName
                        ) 
                    }
                }
            }
        }
    }

    fun testConnection(ip: String, port: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null, connectionStatus = ConnectionStatus.Idle) }
            
            repository.checkStatus(ip, port)
                .onSuccess { response ->
                    if (response.status == 1) {
                         _uiState.update { 
                            it.copy(
                                isLoading = false, 
                                connectionStatus = ConnectionStatus.Success,
                                databaseName = response.database_name ?: ""
                            ) 
                        }
                    } else {
                        _uiState.update { 
                            it.copy(
                                isLoading = false, 
                                connectionStatus = ConnectionStatus.Error,
                                errorMessage = response.message
                            ) 
                        }
                    }
                }
                .onError { error ->
                    _uiState.update { 
                        it.copy(
                            isLoading = false, 
                            connectionStatus = ConnectionStatus.Error,
                            errorMessage = "Error de conexión"
                        ) 
                    }
                }
        }
    }
    
    fun saveSettings(database: String, ip: String, port: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            
            // Verify connection before saving
            repository.checkStatus(ip, port)
                .onSuccess { response ->
                    if (response.status == 1) {
                         // Save if valid
                         repository.saveSettings(
                             com.example.canastaapp.settings.data.database.SettingsEntity(
                                 ip = ip,
                                 port = port,
                                 databaseName = database
                             )
                         )
                         _uiState.update { it.copy(isLoading = false, connectionStatus = ConnectionStatus.Success) }
                         onSuccess()
                    } else {
                        _uiState.update { 
                            it.copy(
                                isLoading = false, 
                                connectionStatus = ConnectionStatus.Error,
                                errorMessage = "No se puede guardar: " + response.message
                            ) 
                        }
                    }
                }
                .onError {
                    _uiState.update { 
                        it.copy(
                            isLoading = false, 
                            connectionStatus = ConnectionStatus.Error,
                            errorMessage = "No se puede guardar: Error de conexión"
                        ) 
                    }
                }
        }
    }
    
    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}
