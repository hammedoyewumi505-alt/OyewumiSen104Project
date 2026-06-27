package com.example.sen104calxpro.ui.components

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * A professional sliding scientific drawer for advanced functions.
 * Width is optimized for one column of buttons.
 */
@Composable
fun ScientificDrawer(
    isOpen: Boolean,
    onButtonClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val scientificButtons = listOf(
        "sin", "cos", "tan", "log", "ln", "√",
        "x²", "x³", "xʸ", "π", "e", "!", "abs", "1/x"
    )

    AnimatedVisibility(
        visible = isOpen,
        enter = slideInHorizontally(initialOffsetX = { -it }) + fadeIn(),
        exit = slideOutHorizontally(targetOffsetX = { -it }) + fadeOut(),
        modifier = modifier.fillMaxHeight()
    ) {
        Surface(
            modifier = Modifier
                .width(100.dp)
                .fillMaxHeight()
                .padding(top = 80.dp, bottom = 16.dp),
            shape = RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.98f),
            shadowElevation = 16.dp,
            tonalElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                scientificButtons.forEach { label ->
                    CalculatorButton(
                        text = label,
                        onClick = { onButtonClick(label) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .padding(horizontal = 8.dp),
                        containerColor = Color.Transparent,
                        contentColor = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }
    }
}
