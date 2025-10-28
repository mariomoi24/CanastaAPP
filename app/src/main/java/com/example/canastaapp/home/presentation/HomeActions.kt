package com.example.canastaapp.home.presentation

/**
 * Contenedor de callbacks para las acciones de la pantalla Home.
 *
 * Agrupa los lambdas para evitar pasar muchos parámetros a `HomeScreen`.
 *
 * @property onAuthenticate Callback para autenticación
 * @property onCreateQuedan Callback para crear quedan
 * @property onQuedansCreated Callback para ver quedan creados
 * @property onCatalogs Callback para catálogos
 * @property onSettings Callback para configuración
 *
 * @example
 * ```kotlin
 * HomeScreen(actions = HomeActions(
 *   onAuthenticate = { /* navigate to auth */ },
 *   onCreateQuedan = { /* open create */ }
 * ))
 * ```
 */
data class HomeActions(
    val onAuthenticate: () -> Unit = {},
    val onCreateQuedan: () -> Unit = {},
    val onQuedansCreated: () -> Unit = {},
    val onCatalogs: () -> Unit = {},
    val onSettings: () -> Unit = {},
    val onLogout: () -> Unit = {},
)