package com.sonymusic.app.presentation.player.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun PitchVisualizer(
    frequencyData: FloatArray,
    modifier: Modifier = Modifier,
    height: Dp = 120.dp,
    barGap: Dp = 8.dp,
    baseColor: Color = MaterialTheme.colorScheme.primary,
    highlightColor: Color = MaterialTheme.colorScheme.tertiary,
    onDisposeVisualizer: () -> Unit = {}
) {
    DisposableEffect(Unit) {
        onDispose {
            onDisposeVisualizer()
        }
    }

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
    ) {
        val width = size.width
        val canvasHeight = size.height
        val barCount = frequencyData.size.coerceAtLeast(1)
        val totalGaps = barGap.toPx() * (barCount - 1)
        val barWidth = (width - totalGaps) / barCount
        val cornerRadiusPx = 4.dp.toPx()

        for (i in 0 until barCount) {
            val amplitude = frequencyData[i].coerceIn(0.1f, 1.0f)
            val barHeight = canvasHeight * amplitude
            val xOffset = i * (barWidth + barGap.toPx())
            val yOffset = canvasHeight - barHeight

            // Pitch shift color: Bass uses baseColor, treble shifts towards highlightColor
            val pitchFraction = if (barCount > 1) i.toFloat() / (barCount - 1) else 0f
            val dynamicBarColor = lerp(baseColor, highlightColor, pitchFraction)

            drawRoundRect(
                color = dynamicBarColor,
                topLeft = Offset(xOffset, yOffset),
                size = Size(barWidth, barHeight),
                cornerRadius = CornerRadius(cornerRadiusPx, cornerRadiusPx)
            )
        }
    }
}
