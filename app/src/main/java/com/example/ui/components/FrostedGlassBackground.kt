package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.MeshOrbBlue
import com.example.ui.theme.MeshOrbCyan
import com.example.ui.theme.MeshOrbPink
import com.example.ui.theme.MeshOrbPurple

@Composable
fun FrostedGlassBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        // Mesh Ambient Glow Orbs
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            // Top Left Purple Mesh Orb Glow
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        MeshOrbPurple,
                        MeshOrbPink.copy(alpha = 0.2f),
                        Color.Transparent
                    ),
                    center = Offset(width * -0.1f, height * 0.05f),
                    radius = width * 0.85f
                ),
                center = Offset(width * -0.1f, height * 0.05f),
                radius = width * 0.85f
            )

            // Bottom Right Blue / Cyan Mesh Orb Glow
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        MeshOrbBlue,
                        MeshOrbCyan.copy(alpha = 0.15f),
                        Color.Transparent
                    ),
                    center = Offset(width * 1.1f, height * 0.85f),
                    radius = width * 0.9f
                ),
                center = Offset(width * 1.1f, height * 0.85f),
                radius = width * 0.9f
            )

            // Center Subtle Purple Highlight Glow
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        MeshOrbPurple.copy(alpha = 0.12f),
                        Color.Transparent
                    ),
                    center = Offset(width * 0.5f, height * 0.45f),
                    radius = width * 0.6f
                ),
                center = Offset(width * 0.5f, height * 0.45f),
                radius = width * 0.6f
            )
        }

        content()
    }
}
