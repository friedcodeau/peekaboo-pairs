package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// Core Storybook Toybox Palette
val WarmCreamSky = Color(0xFFFFFDF7)
val SoftCloudWhite = Color(0xFFFFFFFF)
val SoftWarmSurface = Color(0xFFFFF6E5)
val DeepCocoaInk = Color(0xFF2B213A)
val WarmMutedInk = Color(0xFF6B5B7B)

val SunnyMarigold = Color(0xFFFFB703)
val GoldenStarShadow = Color(0xFFE09100)
val BerryCoral = Color(0xFFFF5D73)
val BerryCoralShadow = Color(0xFFD93B52)
val MeadowMint = Color(0xFF2EC4B6)
val MeadowMintShadow = Color(0xFF1B9A8E)
val SoftSkyBlue = Color(0xFF4CC9F0)
val LavenderPop = Color(0xFF8338EC)
val SoftOutline = Color(0xFFEADFCC)

// World-Specific Atmospheres
data class WorldPalette(
    val backgroundTop: Color,
    val backgroundBottom: Color,
    val primaryAccent: Color,
    val primaryShadow: Color,
    val secondaryAccent: Color,
    val cardBackStart: Color,
    val cardBackEnd: Color,
    val cardBackPattern: Color,
    val cardFaceTint: Color,
    val badgeContainer: Color,
    val badgeContent: Color,
)

val SafariPalette = WorldPalette(
    backgroundTop = Color(0xFFFFF9E6),
    backgroundBottom = Color(0xFFEAF9E0),
    primaryAccent = Color(0xFF38B000),
    primaryShadow = Color(0xFF267D00),
    secondaryAccent = Color(0xFFFF9F1C),
    cardBackStart = Color(0xFF4CC529),
    cardBackEnd = Color(0xFF2B9A1B),
    cardBackPattern = Color(0xFF8CE66B),
    cardFaceTint = Color(0xFFFFFCF0),
    badgeContainer = Color(0xFFFFEAB3),
    badgeContent = Color(0xFF6B4200),
)

val OceanPalette = WorldPalette(
    backgroundTop = Color(0xFFE8FAFF),
    backgroundBottom = Color(0xFFD4F4FC),
    primaryAccent = Color(0xFF0096C7),
    primaryShadow = Color(0xFF006D96),
    secondaryAccent = Color(0xFFFF6B6B),
    cardBackStart = Color(0xFF1AB2E3),
    cardBackEnd = Color(0xFF0077B6),
    cardBackPattern = Color(0xFF7EE0FA),
    cardFaceTint = Color(0xFFF3FCFF),
    badgeContainer = Color(0xFFCFF2FF),
    badgeContent = Color(0xFF004F73),
)

val SpacePalette = WorldPalette(
    backgroundTop = Color(0xFFF2EEFF),
    backgroundBottom = Color(0xFFE3DCFF),
    primaryAccent = Color(0xFF5E60CE),
    primaryShadow = Color(0xFF3E40A6),
    secondaryAccent = Color(0xFFFFC300),
    cardBackStart = Color(0xFF6C6EE0),
    cardBackEnd = Color(0xFF4844AD),
    cardBackPattern = Color(0xFFA6A8FF),
    cardFaceTint = Color(0xFFF9F7FF),
    badgeContainer = Color(0xFFE5DEFF),
    badgeContent = Color(0xFF342E7A),
)

val TreatsPalette = WorldPalette(
    backgroundTop = Color(0xFFFFF0F6),
    backgroundBottom = Color(0xFFFFE5EE),
    primaryAccent = Color(0xFFEC4899),
    primaryShadow = Color(0xFFC22773),
    secondaryAccent = Color(0xFFFFB703),
    cardBackStart = Color(0xFFFF69B4),
    cardBackEnd = Color(0xFFDB3A88),
    cardBackPattern = Color(0xFFFFB0D7),
    cardFaceTint = Color(0xFFFFF8FB),
    badgeContainer = Color(0xFFFFD6E8),
    badgeContent = Color(0xFF831843),
)
