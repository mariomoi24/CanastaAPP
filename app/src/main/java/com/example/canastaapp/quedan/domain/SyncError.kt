package com.example.canastaapp.quedan.domain

import com.example.canastaapp.core.domain.Error

sealed interface SyncError : Error {
    data class Network(val message: String) : SyncError
    data class Validation(val message: String) : SyncError
    data class Unknown(val message: String) : SyncError
}
