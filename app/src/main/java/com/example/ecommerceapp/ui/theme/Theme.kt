package com.example.ecommerceapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
private val RouteColorScheme = lightColorScheme(
    primary = RouteNavy,
    onPrimary = RouteWhite,
    primaryContainer = RouteNavy,
    onPrimaryContainer = RouteWhite,
    secondary = RouteWhite,
    onSecondary = RouteNavyDeep,
    secondaryContainer = RouteWhite,
    onSecondaryContainer = RouteNavyDeep,
    tertiary = RouteWhite,
    onTertiary = RouteNavyDeep,
    background = RouteNavy,
    onBackground = RouteWhite,
    surface = RouteWhite,
    onSurface = RouteNavyDeep,
    surfaceVariant = RouteWhite,
    onSurfaceVariant = RoutePlaceholder,
    outline = RouteWhite,
    error = RouteError,
    onError = RouteNavy
)

private val RouteDarkColorScheme = darkColorScheme(
    primary = RouteNavy,
    onPrimary = RouteWhite,
    primaryContainer = RouteNavy,
    onPrimaryContainer = RouteWhite,
    secondary = RouteWhite,
    onSecondary = RouteNavyDeep,
    secondaryContainer = RouteWhite,
    onSecondaryContainer = RouteNavyDeep,
    tertiary = RouteWhite,
    onTertiary = RouteNavyDeep,
    background = RouteNavy,
    onBackground = RouteWhite,
    surface = RouteWhite,
    onSurface = RouteNavyDeep,
    surfaceVariant = RouteWhite,
    onSurfaceVariant = RoutePlaceholder,
    outline = RouteWhite,
    error = RouteError,
    onError = RouteNavy
)

@Composable
fun EcommerceappTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) RouteDarkColorScheme else RouteColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
