package com.example.canastaapp.auth.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AuthViewModel : ViewModel(){
    private val _state = MutableStateFlow(AuthState())
    val state = _state.asStateFlow()


    fun setUserName(username: String){
        _state.update {
            it.copy(
                username = username
            )
        }
    }

    fun setPassword(password: String){
        _state.update {
            it.copy(
                password = password
            )
        }
    }

    fun signIn(){
        _state.update {
            it.copy(
                isAuthenticated = true
            )
        }
    }

    fun signOut(){
        _state.update {
            it.copy(
                isAuthenticated = false
            )
        }
    }


}