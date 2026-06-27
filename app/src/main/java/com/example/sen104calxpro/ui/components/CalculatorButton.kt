package com.example.sen104calxpro.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Premium reusable calculator button.
 */
@Composable
fun CalculatorButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
    isDoubleWidth: Boolean = false,
    isEqualButton: Boolean = false
) {

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1f,
        label = "button_scale"
    )

    Surface(
        onClick = onClick,
        modifier = modifier
            .padding(6.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }


            .then (
                when {
                    isEqualButton -> Modifier.height(56.dp)

                    isDoubleWidth -> Modifier.aspectRatio(2f / 1f)

                    else -> Modifier.aspectRatio(1f)
                }
            ) ,

        shape = RoundedCornerShape(22.dp),
        color = containerColor,
        contentColor = contentColor,
        shadowElevation = 4.dp,
        interactionSource = interactionSource
    ) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = text,
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold
            )

        }

    }
}