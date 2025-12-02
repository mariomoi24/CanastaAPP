package com.example.canastaapp.community.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.community.data.database.CommunityEntity
import com.example.canastaapp.community.domain.CommunityRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.stateIn

class CommunityViewModel(
    private val communityRepository: CommunityRepository
) : ViewModel() {

    private val _listCommunities: StateFlow<List<CommunityEntity>> = communityRepository.getAll()
        .distinctUntilChanged()                      // evitar emisiones repetidas
        .stateIn(                                    // convertir a StateFlow compartido
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )

    val listCommunities: StateFlow<List<CommunityEntity>> = _listCommunities

}

