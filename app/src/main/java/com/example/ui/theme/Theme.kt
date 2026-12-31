package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val StorybookColorScheme = lightColorScheme(
    primary = BerryCoral,
    onPrimary = SoftCloudWhite,
    primaryContainer = ColorTokens.PrimaryContainer,
    onPrimaryContainer = DeepCocoaInk,
    secondary = MeadowMint,
    onSecondary = SoftCloudWhite,
    secondaryContainer = ColorTokens.SecondaryContainer,
    onSecondaryContainer = DeepCocoaInk,
    tertiary = SunnyMarigold,
    onTertiary = DeepCocoaInk,
    tertiaryContainer = ColorTokens.TertiaryContainer,
    onTertiaryContainer = DeepCocoaInk,
    background = WarmCreamSky,
    onBackground = DeepCocoaInk,
    surface = SoftCloudWhite,
    onSurface = DeepCocoaInk,
    surfaceVariant = SoftWarmSurface,
    onSurfaceVariant = WarmMutedInk,
    outline = SoftOutline,
    outlineVariant = SoftOutline,
)

private object ColorTokens {
    val PrimaryContainer = androidx.compose.ui.graphics.Color(0xFFFFDCE1)
    val SecondaryContainer = androidx.compose.ui.graphics.Color(0xFFD2F5F1)
    val TertiaryContainer = androidx.compose.ui.graphics.Color(0xFFFFF0C2)
}

private val ToyboxShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(32.dp),
)

@Composable
fun PeekabooPairsTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = StorybookColorScheme,
        typography = AppTypography,
        shapes = ToyboxShapes,
        content = content,
    )
}
