package com.example.canastaapp.delivery.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.delivery.data.database.DeliveryEntity
import com.example.canastaapp.delivery.domain.DeliveryRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.stateIn

class DeliveryViewModel(
    private val deliveryRepository: DeliveryRepository
) : ViewModel() {

    private val _listDeliveries: StateFlow<List<DeliveryEntity>> = deliveryRepository.getAll()
        .distinctUntilChanged()                      // evitar emisiones repetidas
        .stateIn(                                    // convertir a StateFlow compartido
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )
    val listDeliveries: StateFlow<List<DeliveryEntity>> = _listDeliveries

}

