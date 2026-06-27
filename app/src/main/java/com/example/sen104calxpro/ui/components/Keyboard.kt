package com.example.sen104calxpro.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Main Calculator Keyboard containing numbers and operations.
 */
@Composable
fun CalculatorKeyboard(
    onButtonClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // Row 1: AC, ⌫, (, ), % (Utility row)
        Row(modifier = Modifier.fillMaxWidth()) {
            listOf("AC", "⌫", "(", ")", "%").forEach { label ->
                CalculatorButton(
                    text = label,
                    onClick = { onButtonClick(label) },
                    modifier = Modifier.weight(1f),
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = MaterialTheme.colorScheme.secondary
                )
            }
        }

        // Row 2: 7, 8, 9, ÷
        Row(modifier = Modifier.fillMaxWidth()) {
            listOf("7", "8", "9").forEach { label ->
                CalculatorButton(
                    text = label,
                    onClick = { onButtonClick(label) },
                    modifier = Modifier.weight(1f),
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
            }
            CalculatorButton(
                text = "÷",
                onClick = { onButtonClick("÷") },
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        }

        // Row 3: 4, 5, 6, ×
        Row(modifier = Modifier.fillMaxWidth()) {
            listOf("4", "5", "6").forEach { label ->
                CalculatorButton(
                    text = label,
                    onClick = { onButtonClick(label) },
                    modifier = Modifier.weight(1f),
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
            }
            CalculatorButton(
                text = "×",
                onClick = { onButtonClick("×") },
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        }

        // Row 4: 1, 2, 3, −
        Row(modifier = Modifier.fillMaxWidth()) {
            listOf("1", "2", "3").forEach { label ->
                CalculatorButton(
                    text = label,
                    onClick = { onButtonClick(label) },
                    modifier = Modifier.weight(1f),
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
            }
            CalculatorButton(
                text = "−",
                onClick = { onButtonClick("−") },
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        }

        // Row 5: ±, 0, ., +
        Row(modifier = Modifier.fillMaxWidth()) {

            listOf("±", "0", ".").forEach { label ->
                CalculatorButton(
                    text = label,
                    onClick = { onButtonClick(label) },
                    modifier = Modifier.weight(1f),
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
            }

            CalculatorButton(
                text = "+",
                onClick = { onButtonClick("+") },
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
    // Row 6: Full-width Equal Button
    Row(
        modifier = Modifier.fillMaxWidth()
    ) {
        CalculatorButton(
            text = "=",
            onClick = { onButtonClick("=") },
            modifier = Modifier.fillMaxWidth(),
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            isEqualButton = true
        )
    }
}