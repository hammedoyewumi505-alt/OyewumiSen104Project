package com.example.sen104calxpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.sen104calxpro.ui.screens.CalculatorScreen
import com.example.sen104calxpro.ui.theme.Sen104CalxProTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Sen104CalxProTheme {
                CalculatorScreen()
            }
        }
    }
}
