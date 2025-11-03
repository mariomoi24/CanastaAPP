package com.example.canastaapp.core.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.auth.domain.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.example.canastaapp.core.domain.Result

class NavHostViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(NavHostState())
    val state = _state.asStateFlow()

    init {
        verifyAuthState()
    }

    fun verifyAuthState(){
        viewModelScope.launch {
            when (val result = authRepository.isAuthenticated()){
                is Result.Success -> {
                    _state.value = _state.value.copy(
                        isAuthenticated = result.data
                    )
                }
                is Result.Error -> {
                    _state.value = _state.value.copy(
                        isAuthenticated = false
                    )
                }
            }
        }
    }

}