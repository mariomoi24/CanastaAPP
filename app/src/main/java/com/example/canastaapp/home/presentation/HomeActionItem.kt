package com.example.canastaapp.home.presentation

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class HomeActionItem(
    val label: String,
    val icon: ImageVector,
    val color: Color,
    val action: () -> Unit
)