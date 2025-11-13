package com.example.canastaapp.producer.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.producer.data.ProducerEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel para gestionar el estado de productores en la UI.
 *
 * Maneja la lógica de presentación y el estado de la pantalla de productores
 * de manera reactiva y resistente a cambios de configuración.
 *
 * @author Diego Rubi
 * @created 2025-11-13
 * @modified 2025-11-13
 *
 * @example
 * ```kotlin
 * val viewModel = ProducerViewModel()
 * val producers by viewModel.listProducers.collectAsState()
 * ```
 */
class ProducerViewModel : ViewModel() {

    private val _listProducers = MutableStateFlow<List<ProducerEntity>>(emptyList())

    /**
     * Estado reactivo con la lista de productores.
     *
     * @return StateFlow que emite la lista de productores actualizada
     */
    val listProducers: StateFlow<List<ProducerEntity>> = _listProducers.asStateFlow()

    init {
        loadProducers()
    }

    /**
     * Carga la lista de productores desde el repositorio.
     *
     * Ejecuta en el contexto de viewModelScope para mantener la corrutina
     * ligada al ciclo de vida del ViewModel.
     */
    private fun loadProducers() {
        viewModelScope.launch {
            try {
                /* 📡 Fetch producers from repository - placeholder for actual API/DB call */
                val producers = emptyList<ProducerEntity>() /* Replace with actual data source */
                _listProducers.value = producers
            } catch (_: Exception) {
                /* 🎯 Log error and keep empty list to prevent UI crash */
                _listProducers.value = emptyList()
            }
        }
    }
}

