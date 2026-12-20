package com.example.theloup.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = LOUPOrange,
    onPrimary = LOUPInk,
    primaryContainer = LOUPOrangeDeep,
    onPrimaryContainer = LOUPSnow,
    secondary = ForestGreen,
    onSecondary = LOUPSnow,
    tertiary = LOUPAmber,
    onTertiary = LOUPInk,
    background = LOUPNight,
    onBackground = LOUPSnow,
    surface = LOUPNight,
    onSurface = LOUPSnow,
    surfaceVariant = LOUPNightVariant,
    onSurfaceVariant = LOUPMutedDark,
    outline = LOUPOutlineDark,
    error = Color(0xFFEF5350),
    onError = LOUPSnow,
    errorContainer = Color(0xFF5C1F1F),
    onErrorContainer = Color(0xFFFFDAD6)
)

private val LightColorScheme = lightColorScheme(
    primary = LOUPOrangeDeep,
    onPrimary = LOUPSnow,
    primaryContainer = LOUPOrangeSoft,
    onPrimaryContainer = LOUPInk,
    secondary = ForestGreen,
    onSecondary = LOUPSnow,
    secondaryContainer = Color(0xFFD7EAD9),
    onSecondaryContainer = Color(0xFF0E2E12),
    tertiary = LOUPAmberDeep,
    onTertiary = LOUPSnow,
    tertiaryContainer = Color(0xFFFFE7B0),
    onTertiaryContainer = Color(0xFF3B2A00),
    background = LOUPSnow,
    onBackground = LOUPInk,
    surface = LOUPSurfaceLight,
    onSurface = LOUPInk,
    surfaceVariant = LOUPSurfaceVariantLight,
    onSurfaceVariant = LOUPMutedLight,
    outline = LOUPOutlineLight,
    error = Color(0xFFC62828),
    onError = LOUPSnow,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002)
)

@Composable
fun TheLoupTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

