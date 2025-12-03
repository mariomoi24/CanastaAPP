package com.example.canastaapp.quedan.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.delivery.data.database.DeliveryEntity
import com.example.canastaapp.delivery.domain.DeliveryRepository
import com.example.canastaapp.producer.data.database.ProducerEntity
import com.example.canastaapp.producer.domain.ProducerRepository
import com.example.canastaapp.quedan.data.database.QuedanEntity
import com.example.canastaapp.quedan.domain.QuedanRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class QuedanViewModel(
    private val repository: QuedanRepository,
    private val deliveryRepository: DeliveryRepository,
    private val producerRepository: ProducerRepository,
    ) : ViewModel() {

    private val _listQuedan: StateFlow<List<QuedanEntity>> = repository.getAll()
        .distinctUntilChanged()                      // evitar emisiones repetidas
        .stateIn(                                    // convertir a StateFlow compartido
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )
    val listQuedan: StateFlow<List<QuedanEntity>> = _listQuedan

    fun insertQuedan(quedanEntity: QuedanEntity) {
        viewModelScope.launch {
            repository.insert(quedanEntity)
        }
    }
    private val _listDeliveries: StateFlow<List<DeliveryEntity>> = deliveryRepository.getAll()
        .distinctUntilChanged()                      // evitar emisiones repetidas
        .stateIn(                                    // convertir a StateFlow compartido
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )
    val listDeliveries: StateFlow<List<DeliveryEntity>> = _listDeliveries

    private val _listProducers: StateFlow<List<ProducerEntity>> = producerRepository.getAll()
        .distinctUntilChanged()                      // evitar emisiones repetidas
        .stateIn(                                    // convertir a StateFlow compartido
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )

    val listProducers: StateFlow<List<ProducerEntity>> = _listProducers

    /**
     * Obtiene el nombre del productor por su ID
     * @param id ID del productor
     * @return Nombre del productor o "Desconocido" si no se encuentra
     */
    fun getProducerName(id: Long): String {
        return _listProducers.value.find { it.id == id }?.name ?: "Productor Desconocido"
    }

    /**
     * Obtiene el nombre de la ruta por su ID
     * @param id ID de la ruta
     * @return Nombre de la ruta o "Desconocido" si no se encuentra
     */
    fun getDeliveryName(id: Long): String {
        return _listDeliveries.value.find { it.id == id }?.name ?: "Ruta Desconocida"
    }
}