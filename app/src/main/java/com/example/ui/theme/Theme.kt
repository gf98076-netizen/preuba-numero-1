package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = DarkSea,
    onPrimary = Color(0xFF0E1C28),
    primaryContainer = HeaderNavalBlue,
    onPrimaryContainer = CreamWhite,
    secondary = DarkBrass,
    onSecondary = Color(0xFF1A1404),
    secondaryContainer = Color(0xFF3A3118),
    onSecondaryContainer = DarkBrass,
    tertiary = DarkRed,
    onTertiary = Color(0xFF280B10),
    tertiaryContainer = BannerCrimsonEnd,
    onTertiaryContainer = CreamWhite,
    background = DarkBg,
    onBackground = DarkInk,
    surface = DarkCard,
    onSurface = DarkInk,
    surfaceVariant = DarkCardAlt,
    onSurfaceVariant = DarkMuted,
    outline = DarkLine,
    outlineVariant = Color(0xFF2B3E50),
)

private val LightColorScheme = lightColorScheme(
    primary = LightSea,
    onPrimary = CreamWhite,
    primaryContainer = Color(0xFFD6E3F3),
    onPrimaryContainer = LightSea,
    secondary = LightBrass,
    onSecondary = CreamWhite,
    secondaryContainer = Color(0xFFF3E4BC),
    onSecondaryContainer = Color(0xFF342502),
    tertiary = LightRed,
    onTertiary = CreamWhite,
    tertiaryContainer = Color(0xFFFADBE0),
    onTertiaryContainer = Color(0xFF560713),
    background = LightBg,
    onBackground = LightInk,
    surface = LightCard,
    onSurface = LightInk,
    surfaceVariant = LightCardAlt,
    onSurfaceVariant = LightMuted,
    outline = LightLine,
    outlineVariant = Color(0xFFD9C79E),
)

private val MaritimeShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

object MaritimeTheme {
    val palette: MaritimePalette
        @Composable
        @ReadOnlyComposable
        get() = LocalMaritimePalette.current
}

@Composable
fun MaritimeTeamTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val maritimePalette = if (darkTheme) DarkMaritimePalette else LightMaritimePalette

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
                WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(LocalMaritimePalette provides maritimePalette) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = MaritimeShapes,
            content = content,
        )
    }
}
