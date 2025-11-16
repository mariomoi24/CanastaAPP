package com.example.canastaapp.quedan.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.quedan.data.database.QuedanEntity
import com.example.canastaapp.quedan.domain.QuedanRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel para gestionar el estado de los registros de "quedan" en la UI.
 *
 * Gestiona la carga reactiva de la lista y la inserción local de nuevos registros.
 * Sigue el flujo de dependencias UI -> ViewModel -> Repository -> DataSource.
 *
 * @created 2025-11-05
 * @modified 2025-11-05
 *
 * @param repository Repositorio para operaciones de persistencia local
 *
 * @example
 * ```kotlin
 * val viewModel = QuedanViewmodel(repository)
 * viewModel.insertQuedan(QuedanEntity(numero = "TMP-1", fecha = "2025-11-05", contactoId = 1L, entregaId = 2L, total = 0.0))
 * ```
 */
class QuedanViewModel(
    private val repository: QuedanRepository
) : ViewModel() {

    private val _listQuedan: StateFlow<List<QuedanEntity>> = repository.getAll()
        .distinctUntilChanged()                      // evitar emisiones repetidas
        .stateIn(                                    // convertir a StateFlow compartido
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )
    val listQuedan: StateFlow<List<QuedanEntity>> = _listQuedan

    /**
     * Inserta un nuevo registro de Quedan en la base de datos local.
     *
     * Realiza la operación en un coroutine scope del ViewModel. El repo retorna
     * un `ResultDatabase<Long>` con el `localId` insertado o el error.
     *
     * @param quedanEntity Entidad a insertar (id de Odoo debe ser null hasta sincronizar)
     * @return Unit
     *
     * @example
     * ```kotlin
     * viewModel.insertQuedan(quedan)
     * ```
     */
    fun insertQuedan(quedanEntity: QuedanEntity) {
        viewModelScope.launch {
            repository.insert(quedanEntity)
        }
    }

}