package com.example.canastaapp.community.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.community.data.database.CommunityEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel para gestionar el estado de comunidades en la UI.
 *
 * Maneja la lógica de presentación y el estado de la pantalla de comunidades
 * de manera reactiva y resistente a cambios de configuración.
 *
 * @created 2025-11-13
 * @modified 2025-11-13
 *
 * @example
 * ```kotlin
 * val viewModel = CommunityViewModel()
 * val communities by viewModel.listCommunities.collectAsState()
 * ```
 */
class CommunityViewModel : ViewModel() {

    private val _listCommunities = MutableStateFlow<List<CommunityEntity>>(emptyList())

    /**
     * Estado reactivo con la lista de comunidades.
     *
     * @return StateFlow que emite la lista de comunidades actualizada
     */
    val listCommunities: StateFlow<List<CommunityEntity>> = _listCommunities.asStateFlow()

    init {
        loadCommunities()
    }

    /**
     * Carga la lista de comunidades desde el repositorio.
     *
     * Ejecuta en el contexto de viewModelScope para mantener la corrutina
     * ligada al ciclo de vida del ViewModel.
     */
    private fun loadCommunities() {
        viewModelScope.launch {
            try {
                /* 📡 Fetch communities from repository - placeholder for actual API/DB call */
                val communities = listOf(
                    CommunityEntity(id = 1L, name = "Comunidad Central"),
                    CommunityEntity(id = 2L, name = "Comunidad Norte"),
                    CommunityEntity(id = 3L, name = "Comunidad Sur"),
                    CommunityEntity(id = 4L, name = "Comunidad Este"),
                    CommunityEntity(id = 5L, name = "Comunidad Oeste")
                )
                _listCommunities.value = communities
            } catch (_: Exception) {
                /* 🎯 Log error and keep empty list to prevent UI crash */
                _listCommunities.value = emptyList()
            }
        }
    }
}

