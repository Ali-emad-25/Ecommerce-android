package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val RouteColorScheme = lightColorScheme(
    primary = RouteBlue,
    onPrimary = OnRouteBlue,
    primaryContainer = Primary90,
    onPrimaryContainer = Primary10,
    secondary = SplashGlow,
    onSecondary = OnRouteBlue,
    secondaryContainer = Primary95,
    onSecondaryContainer = Primary20,
    tertiary = Primary30,
    onTertiary = OnRouteBlue,
    background = RouteBlue,
    onBackground = OnRouteBlue,
    surface = SurfaceWhite,
    onSurface = OnSurfaceDark,
    surfaceVariant = SurfaceSubtle,
    onSurfaceVariant = OnSurfaceMuted,
    outline = OutlineGray,
    error = ErrorRed,
    onError = OnErrorWhite,
    errorContainer = ErrorContainerLight,
    onErrorContainer = OnErrorContainerDark,
)

val RouteShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

@Composable
fun RouteTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = RouteColorScheme,
        typography = RouteTypography,
        shapes = RouteShapes,
        content = content,
    )
}
