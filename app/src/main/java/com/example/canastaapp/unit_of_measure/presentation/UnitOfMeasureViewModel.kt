package com.example.canastaapp.unit_of_measure.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel para gestionar el estado de unidades de medida en la UI.
 *
 * Maneja la lógica de presentación y el estado de la pantalla de unidades de medida
 * de manera reactiva y resistente a cambios de configuración.
 *
 * @created 2025-11-13
 * @modified 2025-11-13
 *
 * @example
 * ```kotlin
 * val viewModel = UnitOfMeasureViewModel()
 * val uoms by viewModel.listUnitOfMeasures.collectAsState()
 * ```
 */
class UnitOfMeasureViewModel : ViewModel() {

    private val _listUnitOfMeasures = MutableStateFlow<List<UnitOfMeasureEntity>>(emptyList())

    /**
     * Estado reactivo con la lista de unidades de medida.
     *
     * @return StateFlow que emite la lista de unidades actualizada
     */
    val listUnitOfMeasures: StateFlow<List<UnitOfMeasureEntity>> = _listUnitOfMeasures.asStateFlow()

    init {
        loadUnitOfMeasures()
    }

    /**
     * Carga la lista de unidades de medida desde el repositorio.
     *
     * Ejecuta en el contexto de viewModelScope para mantener la corrutina
     * ligada al ciclo de vida del ViewModel.
     */
    private fun loadUnitOfMeasures() {
        viewModelScope.launch {
            try {
                /* 📡 Fetch unit of measures from repository - placeholder for actual API/DB call */
                val uoms = listOf(
                    UnitOfMeasureEntity(id = 1L, name = "Unidad"),
                    UnitOfMeasureEntity(id = 2L, name = "Kilogramo (kg)"),
                    UnitOfMeasureEntity(id = 3L, name = "Litro (L)"),
                    UnitOfMeasureEntity(id = 4L, name = "Gramo (g)"),
                    UnitOfMeasureEntity(id = 5L, name = "Docena")
                )
                _listUnitOfMeasures.value = uoms
            } catch (_: Exception) {
                /* 🎯 Log error and keep empty list to prevent UI crash */
                _listUnitOfMeasures.value = emptyList()
            }
        }
    }
}

