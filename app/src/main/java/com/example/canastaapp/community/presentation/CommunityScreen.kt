package com.example.canastaapp.community.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.canastaapp.community.data.database.CommunityEntity
import com.example.canastaapp.core.presentation.CatalogosBaseLayout
import com.example.canastaapp.core.presentation.ui.components.EmptyStateMessage
import com.example.canastaapp.core.presentation.ui.components.EntityCard

@Composable
fun CommunityScreen(
    modifier: Modifier = Modifier,
    viewModel: CommunityViewModel,
    onItemClick: (CommunityEntity) -> Unit = {},
    token: String?,
    onBack: () -> Unit = {}
) {
    val communityList by viewModel.listCommunities.collectAsState()
    CatalogosBaseLayout(
        modifier = modifier,
        token = token,
        onBack = onBack
    ) {
        if (communityList.isEmpty()) {
            EmptyStateMessage(modifier = Modifier)
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(communityList, key = { it.id }) { community ->
                    CommunityCard(community = community, onClick = { onItemClick(community) })
                }
            }
        }
    }

}

@Composable
private fun CommunityCard(
    community: CommunityEntity,
    onClick: () -> Unit
) {
    EntityCard(onClick = onClick) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(text = "Comunidad #${community.id}", style = MaterialTheme.typography.titleMedium)
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(text = "Nombre: ${community.name}")

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "ID: ${community.id}", style = MaterialTheme.typography.bodySmall)
    }
}

