package com.example.canastaapp.producer.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.producer.data.database.ProducerEntity
import com.example.canastaapp.producer.domain.ProducerRepository
import com.example.canastaapp.product.data.database.ProductEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProducerViewModel(
    private val producerRepository: ProducerRepository,
) : ViewModel() {

    private val _listProducers: StateFlow<List<ProducerEntity>> = producerRepository.getAll()
        .distinctUntilChanged()                      // evitar emisiones repetidas
        .stateIn(                                    // convertir a StateFlow compartido
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )

    val listProducers: StateFlow<List<ProducerEntity>> = _listProducers
}

