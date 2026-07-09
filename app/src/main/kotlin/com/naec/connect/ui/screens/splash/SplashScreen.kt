package com.naec.connect.ui.screens.splash

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onNavigateToLogin: () -> Unit
) {
    var isAnimated by remember { mutableStateOf(false) }
    val logoScale by animateFloatAsState(
        targetValue = if (isAnimated) 1f else 0.7f,
        animationSpec = tween(durationMillis = 800, easing = FastOutSlowInEasing),
        label = "LogoScale"
    )
    val contentAlpha by animateFloatAsState(
        targetValue = if (isAnimated) 1f else 0f,
        animationSpec = tween(durationMillis = 900, easing = FastOutSlowInEasing),
        label = "ContentAlpha"
    )
    val particlesAlpha by animateFloatAsState(
        targetValue = if (isAnimated) 0.85f else 0.3f,
        animationSpec = tween(durationMillis = 1200),
        label = "ParticlesAlpha"
    )

    LaunchedEffect(Unit) {
        isAnimated = true
        delay(2200)
        onNavigateToLogin()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFF2FBF5),
                        Color(0xFFE6F5EA),
                        Color(0xFFD9EFE1)
                    )
                )
            )
    ) {
        ParticleBackground(alpha = particlesAlpha)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .wrapContentSize(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(220.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .scale(logoScale)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0xFFD9F1E3),
                                Color(0xFFFFFFFF)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                androidx.compose.foundation.Image(
                    painter = androidx.compose.ui.res.painterResource(id = com.naec.connect.R.mipmap.ic_launcher_round),
                    contentDescription = "NAEC Logo",
                    modifier = Modifier.size(120.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.alpha(contentAlpha)
            ) {
                Text(
                    text = "Welcome to",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color(0xFF0F5132),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = androidx.compose.ui.Modifier.height(6.dp))

                Text(
                    text = "NAEC CONNECT",
                    style = MaterialTheme.typography.displaySmall,
                    color = Color(0xFF174D2C),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Your Digital Workplace & Collaboration Platform",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color(0xFF3F6D57),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "\"Connecting Innovation,\nResearch & Excellence\"",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF2A5A35).copy(alpha = 0.85f),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(32.dp))

                AnimatedVisibility(visible = contentAlpha > 0.7f) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(
                                color = Color(0xFF2E7D32),
                                strokeWidth = 3.dp,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "Initializing secure workspace...",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF1E472A)
                            )
                        }

                        Text(
                            text = "Version 1.0.0",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.65f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ParticleBackground(alpha: Float) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val width = size.width
        val height = size.height
        val particles = listOf(
            Offset(width * 0.18f, height * 0.15f),
            Offset(width * 0.82f, height * 0.18f),
            Offset(width * 0.28f, height * 0.45f),
            Offset(width * 0.72f, height * 0.38f),
            Offset(width * 0.15f, height * 0.72f),
            Offset(width * 0.87f, height * 0.68f),
            Offset(width * 0.45f, height * 0.55f),
            Offset(width * 0.52f, height * 0.80f)
        )

        particles.forEachIndexed { index, center ->
            drawCircle(
                color = Color.White.copy(alpha = alpha * 0.08f),
                radius = 18f + index * 2,
                center = center
            )
            drawCircle(
                color = Color(0xFF76D7FF).copy(alpha = alpha * 0.06f),
                radius = 8f + (index % 3) * 4,
                center = center,
                style = Stroke(width = 1.5f)
            )
        }

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFF2E7D32).copy(alpha = 0.08f),
                    Color.Transparent
                )
            ),
            radius = width * 0.35f,
            center = Offset(width * 0.5f, height * 0.3f)
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFF66BB6A).copy(alpha = 0.07f),
                    Color.Transparent
                )
            ),
            radius = width * 0.28f,
            center = Offset(width * 0.6f, height * 0.75f)
        )
    }
}
