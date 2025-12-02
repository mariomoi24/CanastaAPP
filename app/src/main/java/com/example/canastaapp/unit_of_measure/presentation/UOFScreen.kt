package com.example.canastaapp.unit_of_measure.presentation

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
import com.example.canastaapp.core.presentation.CatalogosBaseLayout
import com.example.canastaapp.core.presentation.ui.components.EmptyStateMessage
import com.example.canastaapp.core.presentation.ui.components.EntityCard
import com.example.canastaapp.unit_of_measure.data.database.UnitOfMeasureEntity

@Composable
fun UOFScreen(
    modifier: Modifier = Modifier,
    viewModel: UnitOfMeasureViewModel,
    onItemClick: (UnitOfMeasureEntity) -> Unit = {},
    token: String?,
    onBack: () -> Unit = {}
) {
    val uomList by viewModel.listUnitOfMeasures.collectAsState()
    CatalogosBaseLayout(
        modifier = modifier,
        token = token,
        onBack = onBack
    ) {
        if (uomList.isEmpty()) {
            EmptyStateMessage(modifier = Modifier)
        } else
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(uomList, key = { it.id }) { uom ->
                    UnitOfMeasureCard(uom = uom, onClick = { onItemClick(uom) })
                }
            }
    }
}

@Composable
private fun UnitOfMeasureCard(
    uom: UnitOfMeasureEntity,
    onClick: () -> Unit
) {
    EntityCard(onClick = onClick) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(text = "UOM #${uom.id}", style = MaterialTheme.typography.titleMedium)
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(text = "Nombre: ${uom.name}")

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "ID: ${uom.id}", style = MaterialTheme.typography.bodySmall)
    }
}
