package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val TastiqColorScheme = darkColorScheme(
    primary = RoyalGold,
    onPrimary = EspressoText,
    primaryContainer = DeepMaroonElevated,
    onPrimaryContainer = RoyalGoldLight,
    secondary = RoyalGoldLight,
    onSecondary = EspressoText,
    secondaryContainer = DeepMaroonSurface,
    onSecondaryContainer = CreamText,
    tertiary = WhatsAppEmerald,
    onTertiary = CreamText,
    background = DeepMaroon,
    onBackground = CreamText,
    surface = WarmCream,
    onSurface = EspressoText,
    surfaceVariant = WarmCreamSoft,
    onSurfaceVariant = MutedBrownText,
    surfaceContainer = DeepMaroonDark,
    surfaceContainerHigh = DeepMaroonElevated,
    outline = GoldBorder,
    error = NonVegRed,
    onError = CreamText
)

val TastiqShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun TastiqTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = TastiqColorScheme,
        typography = TastiqTypography,
        shapes = TastiqShapes,
        content = content
    )
}
