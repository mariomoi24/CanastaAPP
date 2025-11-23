package com.example.canastaapp.community.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.canastaapp.community.data.database.CommunityEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CommunityViewModel : ViewModel() {

    private val _listCommunities = MutableStateFlow<List<CommunityEntity>>(emptyList())

    val listCommunities: StateFlow<List<CommunityEntity>> = _listCommunities.asStateFlow()

    init {
        loadCommunities()
    }

    private fun loadCommunities() {
        viewModelScope.launch {
            try {
                /* 📡 Fetch communities from repository - placeholder for actual API/DB call */
                val communities = listOf(
                    CommunityEntity(id = 1L, name = "Comunidad Central"),
                    CommunityEntity(id = 2L, name = "Comunidad Norte"),
                    CommunityEntity(id = 3L, name = "Comunidad Sur"),
                    CommunityEntity(id = 4L, name = "Comunidad Este"),
                    CommunityEntity(id = 5L, name = "Comunidad Oeste")
                )
                _listCommunities.value = communities
            } catch (_: Exception) {
                /* 🎯 Log error and keep empty list to prevent UI crash */
                _listCommunities.value = emptyList()
            }
        }
    }
}

