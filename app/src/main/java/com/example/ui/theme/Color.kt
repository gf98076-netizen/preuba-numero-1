package com.example.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Light Parchment Nautical Palette
val LightBg = Color(0xFFF0E4C6)
val LightCard = Color(0xFFFBF5E2)
val LightCardAlt = Color(0xFFEFE2BE)
val LightInk = Color(0xFF17283A)
val LightMuted = Color(0xFF43576D)
val LightSea = Color(0xFF0F2F57)
val LightBrass = Color(0xFFA67A14)
val LightRed = Color(0xFFA8142A)
val LightLine = Color(0xFF8E7748)

// Dark Deep Ocean Nautical Palette
val DarkBg = Color(0xFF101D29)
val DarkCard = Color(0xFF1B2C3B)
val DarkCardAlt = Color(0xFF223648)
val DarkInk = Color(0xFFF2F4F6)
val DarkMuted = Color(0xFFB7C4D0)
val DarkSea = Color(0xFFA9D8E8)
val DarkBrass = Color(0xFFE4BD54)
val DarkRed = Color(0xFFF0A0A8)
val DarkLine = Color(0xFF3D556B)

// Shared Maritime Banner & Signal Colors
val HeaderNavalBlue = Color(0xFF073D9C)
val BannerCrimsonStart = Color(0xFF880D20)
val BannerCrimsonEnd = Color(0xFF6B0919)
val BannerNavyStart = Color(0xFF0F2F57)
val BannerNavyEnd = Color(0xFF081F3D)
val BannerCommanderBg = Color(0xFFF3E2B0)
val BannerCommanderText = Color(0xFF2B2004)
val SignalBlue = Color(0xFF0B3D91)
val SignalBlueDeep = Color(0xFF082A66)
val SignalRed = Color(0xFFD21034)
val SignalRedDeep = Color(0xFF8F0B24)
val SignalYellow = Color(0xFFFFD100)
val CreamWhite = Color(0xFFFFF9E9)

@Immutable
data class MaritimePalette(
    val isDark: Boolean,
    val background: Color,
    val card: Color,
    val cardElevated: Color,
    val ink: Color,
    val muted: Color,
    val sea: Color,
    val brass: Color,
    val red: Color,
    val borderSubtle: Color,
    val goldWash: Color,
    val seaWash: Color,
    val chartGrid: Color,
    val chartAccent: Color,
)

val LightMaritimePalette = MaritimePalette(
    isDark = false,
    background = LightBg,
    card = LightCard,
    cardElevated = LightCardAlt,
    ink = LightInk,
    muted = LightMuted,
    sea = LightSea,
    brass = LightBrass,
    red = LightRed,
    borderSubtle = LightLine.copy(alpha = 0.28f),
    goldWash = Color(0xFFC5961B).copy(alpha = 0.14f),
    seaWash = LightSea.copy(alpha = 0.08f),
    chartGrid = Color(0xFF6E5A37).copy(alpha = 0.10f),
    chartAccent = Color(0xFF8D723A).copy(alpha = 0.18f),
)

val DarkMaritimePalette = MaritimePalette(
    isDark = true,
    background = DarkBg,
    card = DarkCard,
    cardElevated = DarkCardAlt,
    ink = DarkInk,
    muted = DarkMuted,
    sea = DarkSea,
    brass = DarkBrass,
    red = DarkRed,
    borderSubtle = Color.White.copy(alpha = 0.16f),
    goldWash = DarkBrass.copy(alpha = 0.16f),
    seaWash = DarkSea.copy(alpha = 0.12f),
    chartGrid = Color(0xFFDCE6EE).copy(alpha = 0.06f),
    chartAccent = DarkBrass.copy(alpha = 0.14f),
)

val LocalMaritimePalette = staticCompositionLocalOf { DarkMaritimePalette }
