package com.example.canastaapp.core.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.auth.data.database.AuthEntity
import com.example.canastaapp.auth.domain.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NavHostViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(NavHostState())
    val state = _state.asStateFlow()

    private val _isLoggedIn: StateFlow<Boolean> = authRepository.isAuthenticated()
        .distinctUntilChanged()                      // evitar emisiones repetidas
        .stateIn(                                    // convertir a StateFlow compartido
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = false
        )

    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn

    private val _getToken: StateFlow<String?> = authRepository.getToken()
        .distinctUntilChanged()                      // evitar emisiones repetidas
        .stateIn(                                    // convertir a StateFlow compartido
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = null
        )

    val getToken: StateFlow<String?> = _getToken

    private val _authData: StateFlow<AuthEntity?> = authRepository.getAuth()
        .distinctUntilChanged()                      // evitar emisiones repetidas
        .stateIn(                                    // convertir a StateFlow compartido
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = null
        )

    val authData: StateFlow<AuthEntity?> = _authData

    init {
        viewModelScope.launch {
            try {
                authRepository.isAuthenticated()
                    .distinctUntilChanged()
                    .first()
                authRepository.getAuth()
                    .distinctUntilChanged()
                    .first()
            } finally {
                _state.value = _state.value.copy(isLoading = false)
            }
        }
    }

}