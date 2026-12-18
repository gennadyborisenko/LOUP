package com.example.theloup.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = WolfOrange,
    onPrimary = NightBlue,
    secondary = ForestGreen,
    tertiary = WolfAmber,
    background = NightBlue,
    surface = MoonGray,
    onBackground = SnowWhite,
    onSurface = SnowWhite
)

private val LightColorScheme = lightColorScheme(
    primary = WolfOrangeDark,
    onPrimary = SnowWhite,
    secondary = ForestGreen,
    tertiary = WolfAmber,
    background = SnowWhite
)

@Composable
fun TheLoupTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
