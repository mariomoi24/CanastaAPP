package com.example.canastaapp.unit_of_measure.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity
import com.example.canastaapp.unit_of_measure.domain.UnitOfMeasureRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.stateIn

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
class UnitOfMeasureViewModel (
    private val unitOfMeasureRepository: UnitOfMeasureRepository
): ViewModel() {
    private val _listUnitOfMeasures: StateFlow<List<UnitOfMeasureEntity>> = unitOfMeasureRepository.getAll()
        .distinctUntilChanged()                      // evitar emisiones repetidas
        .stateIn(                                    // convertir a StateFlow compartido
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )
    val listUnitOfMeasures: StateFlow<List<UnitOfMeasureEntity>> = _listUnitOfMeasures
}

