package com.example.sen104calxpro.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Collapsible Scientific Panel containing advanced math functions.
 */
@Composable
fun ScientificPanel(
    onButtonClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var isExpanded by remember { mutableStateOf(false) }
    
    val scientificButtons = listOf(
        "sin", "cos", "tan", "asin", "acos", "atan",
        "log", "ln", "√", "x²", "x³", "xʸ",
        "π", "e", "!", "1/x", "abs"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
        )
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { isExpanded = !isExpanded }
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isExpanded) "▼ Scientific Functions" else "▶ Scientific Functions",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Bold
                )
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                ) {
                    // Arrange buttons in adaptive rows (4 per row)
                    scientificButtons.chunked(4).forEach { rowButtons ->
                        Row(modifier = Modifier.fillMaxWidth()) {
                            rowButtons.forEach { label ->
                                CalculatorButton(
                                    text = label,
                                    onClick = { onButtonClick(label) },
                                    modifier = Modifier.weight(1f),
                                    containerColor = Color.Transparent, // Subtle look for scientific
                                    contentColor = MaterialTheme.colorScheme.secondary
                                )
                            }
                            // Add spacers if the last row is not full
                            if (rowButtons.size < 4) {
                                repeat(4 - rowButtons.size) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// Extension to allow custom colors for scientific buttons in CalculatorButton
// Adding it here for brevity since it's small, but ideally in a shared place.

