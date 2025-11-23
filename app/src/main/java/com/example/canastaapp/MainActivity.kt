package com.example.canastaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.canastaapp.core.domain.navigation.NavHost
import com.example.canastaapp.core.presentation.ui.theme.CanastaAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CanastaAppTheme {
                NavHost(
                    finish = {
                        finish()
                    }
                )
            }
        }
    }
}