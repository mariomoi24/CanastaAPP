package com.example.canastaapp.producer.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.producer.data.database.ProducerEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProducerViewModel : ViewModel() {

    private val _listProducers = MutableStateFlow<List<ProducerEntity>>(emptyList())
    val listProducers: StateFlow<List<ProducerEntity>> = _listProducers.asStateFlow()

    init {
        loadProducers()
    }

    private fun loadProducers() {
        viewModelScope.launch {
            try {
                /* 📡 Fetch producers from repository - placeholder for actual API/DB call */
                val producers = listOf(
                    ProducerEntity(id = 1L, name = "Juan Pérez", communityId = 1L, isProducer = true),
                    ProducerEntity(id = 2L, name = "María García", communityId = 2L, isProducer = true),
                    ProducerEntity(id = 3L, name = "Carlos López", communityId = 1L, isProducer = true),
                    ProducerEntity(id = 4L, name = "Ana Martínez", communityId = 3L, isProducer = true),
                    ProducerEntity(id = 5L, name = "Felipe Rodríguez", communityId = 2L, isProducer = true)
                )
                _listProducers.value = producers
            } catch (_: Exception) {
                /* 🎯 Log error and keep empty list to prevent UI crash */
                _listProducers.value = emptyList()
            }
        }
    }
}

