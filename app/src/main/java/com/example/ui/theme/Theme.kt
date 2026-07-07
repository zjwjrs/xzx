package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = NaturalDarkPrimary,
    secondary = NaturalDarkSecondary,
    tertiary = NaturalDarkTertiary,
    background = NaturalDarkBackground,
    surface = NaturalDarkSurface,
    onPrimary = NaturalDarkBackground,
    onSecondary = NaturalDarkTextPrimary,
    onTertiary = NaturalDarkBackground,
    onBackground = NaturalDarkTextPrimary,
    onSurface = NaturalDarkTextPrimary,
    secondaryContainer = Color(0xFF2C3524),
    onSecondaryContainer = Color(0xFFFBFDF8),
    surfaceVariant = Color(0xFF2A3123),
    onSurfaceVariant = Color(0xFFA3B19B)
)

private val LightColorScheme = lightColorScheme(
    primary = NaturalPrimary,
    secondary = NaturalSecondary,
    tertiary = NaturalTertiary,
    background = NaturalBackground,
    surface = NaturalSurface,
    onPrimary = NaturalSurface,
    onSecondary = NaturalTextPrimary,
    onTertiary = NaturalTextPrimary,
    onBackground = NaturalTextPrimary,
    onSurface = NaturalTextPrimary,
    secondaryContainer = Color(0xFFE3E9D9),
    onSecondaryContainer = Color(0xFF191E14),
    surfaceVariant = Color(0xFFF0F4EB),
    onSurfaceVariant = Color(0xFF56624B)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Set false to prioritize our elegant custom Rose theme!
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
