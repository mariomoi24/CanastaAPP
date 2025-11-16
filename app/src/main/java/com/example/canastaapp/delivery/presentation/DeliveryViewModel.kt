package com.example.canastaapp.delivery.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.delivery.data.database.DeliveryEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel para gestionar el estado de entregas en la UI.
 *
 * Maneja la lógica de presentación y el estado de la pantalla de entregas
 * de manera reactiva y resistente a cambios de configuración.
 *
 * @created 2025-11-13
 * @modified 2025-11-13
 *
 * @example
 * ```kotlin
 * val viewModel = DeliveryViewModel()
 * val deliveries by viewModel.listDeliveries.collectAsState()
 * ```
 */
class DeliveryViewModel : ViewModel() {

    private val _listDeliveries = MutableStateFlow<List<DeliveryEntity>>(emptyList())

    /**
     * Estado reactivo con la lista de entregas.
     *
     * @return StateFlow que emite la lista de entregas actualizada
     */
    val listDeliveries: StateFlow<List<DeliveryEntity>> = _listDeliveries.asStateFlow()

    init {
        loadDeliveries()
    }

    /**
     * Carga la lista de entregas desde el repositorio.
     *
     * Ejecuta en el contexto de viewModelScope para mantener la corrutina
     * ligada al ciclo de vida del ViewModel.
     */
    private fun loadDeliveries() {
        viewModelScope.launch {
            try {
                /* 📡 Fetch deliveries from repository - placeholder for actual API/DB call */
                val deliveries = listOf(
                    DeliveryEntity(id = 1L, name = "Entrega Lunes"),
                    DeliveryEntity(id = 2L, name = "Entrega Martes"),
                    DeliveryEntity(id = 3L, name = "Entrega Miércoles"),
                    DeliveryEntity(id = 4L, name = "Entrega Jueves"),
                    DeliveryEntity(id = 5L, name = "Entrega Viernes")
                )
                _listDeliveries.value = deliveries
            } catch (_: Exception) {
                /* 🎯 Log error and keep empty list to prevent UI crash */
                _listDeliveries.value = emptyList()
            }
        }
    }
}

