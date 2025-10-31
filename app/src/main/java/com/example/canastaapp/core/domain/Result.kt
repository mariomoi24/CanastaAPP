package com.example.canastaapp.core.domain

/**
 * Tipo resultado estándar para operaciones que pueden fallar.
 *
 * Proporciona una representación segura y tipada de éxito y error
 * para evitar nulos y excepciones sin capturar.
 *
 * @author Diego Rubi
 * @created 2025-10-27
 * @modified 2025-10-31
 */
sealed class Result<T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error<T>(val error: Exception) : Result<T>()

    fun <R> map(transform: (T) -> R): Result<R> = when (this) {
        is Success -> Success(transform(data))
        is Error -> Error(error)
    }
}

