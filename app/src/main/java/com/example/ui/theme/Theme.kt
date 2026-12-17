package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val MoretechLightColorScheme = lightColorScheme(
    primary = MoretechDeepBlue,
    onPrimary = Color.White,
    primaryContainer = MoretechIceBlue,
    onPrimaryContainer = MoretechDeepBlue,
    secondary = MoretechOrange,
    onSecondary = Color.White,
    secondaryContainer = MoretechOrangeContainer,
    onSecondaryContainer = MoretechOrangeOnContainer,
    tertiary = MoretechSlateBlue,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFDCE8F5),
    onTertiaryContainer = MoretechDeepBlue,
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    outline = LightOutline,
    outlineVariant = LightOutlineVariant,
    error = ErrorRed,
    onError = Color.White
)

private val MoretechDarkColorScheme = darkColorScheme(
    primary = MoretechSkyBlue,
    onPrimary = Color.White,
    primaryContainer = MoretechSlateBlue,
    onPrimaryContainer = Color(0xFFE0EEFF),
    secondary = MoretechOrangeLight,
    onSecondary = Color(0xFF2B1200),
    secondaryContainer = Color(0xFF5A2506),
    onSecondaryContainer = Color(0xFFFFDCC7),
    tertiary = Color(0xFF60A5FA),
    onTertiary = Color(0xFF0A1D30),
    tertiaryContainer = DarkSurfaceVariant,
    onTertiaryContainer = DarkOnSurface,
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    error = DarkErrorRed,
    onError = Color(0xFF450A0A)
)

val MoretechShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun MoretechTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) MoretechDarkColorScheme else MoretechLightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MoretechTypography,
        shapes = MoretechShapes,
        content = content
    )
}
