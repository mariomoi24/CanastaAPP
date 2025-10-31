package com.example.canastaapp.auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.auth.domain.AuthRepository
import com.example.canastaapp.core.domain.Result
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel para manejar estado de autenticación y operaciones relacionadas.
 *
 * Recibe una abstracción [AuthRepository] que encapsula el acceso a datos.
 *
 * @param repository Repositorio de autenticación inyectado
 * @created 2025-10-27
 * @modified 2025-10-31
 */
class AuthViewModel(
    private val repository: AuthRepository
) : ViewModel() {
    private val _state = MutableStateFlow(AuthState())
    val state = _state.asStateFlow()

    fun setUserName(username: String) {
        _state.update { it.copy(username = username) }
    }

    fun setPassword(password: String) {
        _state.update { it.copy(password = password) }
    }

    fun insertAuth(entity: com.example.canastaapp.auth.data.AuthEntity, callback: (Result<Long>) -> Unit) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            when (val result = repository.insertAuth(entity)) {
                is Result.Success -> {
                    _state.update { it.copy(isLoading = false) }
                    callback(result)
                }
                is Result.Error -> {
                    _state.update { it.copy(isLoading = false, error = result.error.message) }
                    callback(result)
                }
            }
        }
    }

    fun signIn() {
        _state.update { it.copy(isAuthenticated = true) }
    }

    fun signOut() {
        _state.update { it.copy(isAuthenticated = false) }
    }

}