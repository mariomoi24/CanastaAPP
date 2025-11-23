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

    fun insertQuedan(quedanEntity: QuedanEntity) {
        viewModelScope.launch {
            repository.insert(quedanEntity)
        }
    }

}