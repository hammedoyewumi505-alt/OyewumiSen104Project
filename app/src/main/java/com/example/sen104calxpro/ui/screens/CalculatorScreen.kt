package com.example.sen104calxpro.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import com.example.sen104calxpro.calculator.CalculatorEngine
import com.example.sen104calxpro.ui.components.CalculatorKeyboard
import com.example.sen104calxpro.ui.components.DisplayPanel
import com.example.sen104calxpro.ui.components.ScientificDrawer

/**
 * The main Calculator Screen.
 * Orchestrates the DisplayPanel, ScientificDrawer, and Keyboard.
 * Connected to the CalculatorEngine for logic evaluation.
 */
@Composable
fun CalculatorScreen() {
    val engine = remember { CalculatorEngine() }
    val expression by engine.expression
    val result by engine.result
    var isDrawerOpen by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            // SECTION 1: Large Display Panel
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.BottomEnd
            ) {
                DisplayPanel(
                    expression = expression,
                    result = result
                )
            }

            // SECTION 2: Calculator Keyboard
            CalculatorKeyboard(
                onButtonClick = { label -> engine.onButtonClick(label) },
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        // Hamburger Icon to toggle Scientific Drawer
        // Custom drawn to avoid missing icon dependencies
        val iconColor = MaterialTheme.colorScheme.secondary
        IconButton(
            onClick = { isDrawerOpen = !isDrawerOpen },
            modifier = Modifier
                .statusBarsPadding()
                .padding(16.dp)
                .align(Alignment.TopStart)
        ) {
            Canvas(modifier = Modifier.size(24.dp)) {
                val strokeWidth = 2.dp.toPx()
                drawLine(
                    color = iconColor,
                    start = Offset(0f, size.height * 0.2f),
                    end = Offset(size.width, size.height * 0.2f),
                    strokeWidth = strokeWidth,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = iconColor,
                    start = Offset(0f, size.height * 0.5f),
                    end = Offset(size.width, size.height * 0.5f),
                    strokeWidth = strokeWidth,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = iconColor,
                    start = Offset(0f, size.height * 0.8f),
                    end = Offset(size.width, size.height * 0.8f),
                    strokeWidth = strokeWidth,
                    cap = StrokeCap.Round
                )
            }
        }

        // Scientific Drawer Overlay
        ScientificDrawer(
            isOpen = isDrawerOpen,
            onButtonClick = { label -> 
                engine.onButtonClick(label)
            }
        )
    }
}
