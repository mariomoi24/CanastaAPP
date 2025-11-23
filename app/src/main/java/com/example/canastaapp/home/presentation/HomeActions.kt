package com.example.canastaapp.home.presentation

data class HomeActions(
    val onAuthenticate: () -> Unit = {},
    val onCreateQuedan: () -> Unit = {},
    val onQuedansCreated: () -> Unit = {},
    val onCatalogs: () -> Unit = {},
    val onSettings: () -> Unit = {},
    val onLogout: () -> Unit = {},
)