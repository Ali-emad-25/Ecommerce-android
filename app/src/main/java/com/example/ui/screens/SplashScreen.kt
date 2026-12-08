package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.RouteLogo
import com.example.ui.theme.Primary90
import com.example.ui.theme.RouteBlue
import com.example.ui.theme.SplashGlow
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    isSessionLoaded: Boolean,
    isAuthenticated: Boolean,
    onContinue: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val logoAlpha = remember { Animatable(0f) }
    val logoScale = remember { Animatable(0.92f) }
    val actionDescription = stringResource(id = R.string.cd_splash_action)

    LaunchedEffect(Unit) {
        logoAlpha.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing),
        )
    }
    LaunchedEffect(Unit) {
        logoScale.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 480, easing = FastOutSlowInEasing),
        )
    }

    LaunchedEffect(isSessionLoaded) {
        if (isSessionLoaded) {
            delay(1300L)
            onContinue(isAuthenticated)
        }
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxSize()
            .background(RouteBlue),
    ) {
        // Top and bottom ambient radial glows matching Splash_Screen.html
        Canvas(modifier = Modifier.fillMaxSize()) {
            val glowRadius = size.width * 0.62f
            // Top ambient glow
            scale(scaleX = 1.45f, scaleY = 0.78f, pivot = Offset(size.width / 2f, 0f)) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            SplashGlow.copy(alpha = 0.55f),
                            SplashGlow.copy(alpha = 0.24f),
                            Color.Transparent,
                        ),
                        center = Offset(size.width / 2f, 0f),
                        radius = glowRadius,
                    ),
                    radius = glowRadius,
                    center = Offset(size.width / 2f, 0f),
                )
            }
            // Bottom ambient glow
            scale(scaleX = 1.45f, scaleY = 0.78f, pivot = Offset(size.width / 2f, size.height)) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            SplashGlow.copy(alpha = 0.55f),
                            SplashGlow.copy(alpha = 0.24f),
                            Color.Transparent,
                        ),
                        center = Offset(size.width / 2f, size.height),
                        radius = glowRadius,
                    ),
                    radius = glowRadius,
                    center = Offset(size.width / 2f, size.height),
                )
            }
        }

        val interactionSource = remember { MutableInteractionSource() }
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 16.dp)
                .clip(MaterialTheme.shapes.small)
                .clickable(
                    interactionSource = interactionSource,
                    indication = ripple(color = Primary90),
                    role = Role.Button,
                    onClick = { if (isSessionLoaded) onContinue(isAuthenticated) },
                )
                .semantics { contentDescription = actionDescription }
                .padding(12.dp)
                .alpha(logoAlpha.value)
                .scale(logoScale.value)
                .testTag("splash_logo_button"),
        ) {
            RouteLogo(width = 260.dp)
        }
    }
}
