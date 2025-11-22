package com.example.canastaapp.auth.presentation

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.auth.data.database.AuthEntity
import com.example.canastaapp.auth.data.network.AuthRequest
import com.example.canastaapp.auth.domain.AuthDataSource
import com.example.canastaapp.auth.domain.AuthRepository
import com.example.canastaapp.core.domain.ResultDatabase
import com.example.canastaapp.core.domain.onError
import com.example.canastaapp.core.domain.onSuccess
import com.example.canastaapp.core.presentation.toString
import com.example.canastaapp.unit_of_measure.presentation.UnitOfMeasureViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.dsl.koinApplication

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
    private val context : Context = koinApplication().koin.get(),
    private val repository: AuthRepository,
    private val dataSource: AuthDataSource,
) : ViewModel() {
    private val _state = MutableStateFlow(AuthState())
    val state = _state.asStateFlow()

    fun setUserName(username: String) {
        _state.update {
            it.copy(
                username = username,
                usernameTouched = it.usernameTouched || username != it.username
            )
        }
    }

    fun setPassword(password: String) {
        _state.update {
            it.copy(
                password = password,
                passwordTouched = it.passwordTouched || password != it.password
            )
        }
    }

    fun doLogin(
        entity: AuthEntity,
        onSuccess:()-> Unit,
        onError : (String)-> Unit,
    ) {
        val login = AuthRequest(
            method =  "credentials",
            database = "canasta_campesina",
            username = entity.username,
            password = entity.token
        )
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            dataSource.login(login)
                .onSuccess { result ->
                    _state.update { it.copy(isLoading = false) }
                    val loginUser = AuthEntity(
                        username = entity.username,
                        token = result.token
                    )
                    saveDatabaseAuth(
                        entity = loginUser,
                        onSuccess = {
                            _state.update { it.copy(isLoading = false) }
                            onSuccess()
                        },
                        onError = {
                            _state.update { it.copy(isLoading = false) }
                            onError(it)
                        }
                    )
                    onSuccess()
                }.onError { error ->
                    _state.update { it.copy(isLoading = false )}
                    onError(
                        error.toString(context)
                    )
                }
        }
    }

    private fun saveDatabaseAuth(
        entity: AuthEntity,
        onSuccess: () -> Unit = {},
        onError: (String) -> Unit = {},
    ) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            when (val result = repository.insertAuth(entity)) {
                is ResultDatabase.Success -> {
                    _state.update { it.copy(isLoading = false) }
                    onSuccess()
                }

                is ResultDatabase.Error -> {
                    _state.update { it.copy(isLoading = false, error = result.error.message) }
                    onError(result.error.message?:"Error en base de datos")
                }
            }
        }
    }

    fun signOut() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            _state.update {
                when (val result = repository.logout()) {
                    is ResultDatabase.Success -> {
                        it.copy(isLoading = false)
                    }

                    is ResultDatabase.Error -> {
                        it.copy(error = result.error.message)
                    }
                }
            }
        }
    }

}