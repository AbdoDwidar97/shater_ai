package me.dwidar.shaterai.feature.ui_kit_feature.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

internal val ShaterLightColorScheme: ColorScheme = lightColorScheme(
    primary = Navy700,
    onPrimary = White,
    primaryContainer = Navy700,
    onPrimaryContainer = White,
    inversePrimary = Orange400,
    secondary = Orange700,
    onSecondary = White,
    secondaryContainer = Peach100,
    onSecondaryContainer = Rust900,
    tertiary = Orange800,
    onTertiary = White,
    tertiaryContainer = Sand100,
    onTertiaryContainer = Ink900,
    background = Cream50,
    onBackground = Ink900,
    surface = White,
    onSurface = Ink900,
    surfaceVariant = Sand100,
    onSurfaceVariant = Slate600,
    surfaceTint = Navy700,
    inverseSurface = Ink900,
    inverseOnSurface = Cream50,
    error = Red600,
    onError = White,
    errorContainer = Rose100,
    onErrorContainer = Maroon950,
    outline = Sand200,
    outlineVariant = Sand200,
    scrim = Scrim50,
    surfaceBright = White,
    surfaceDim = Sand100,
    surfaceContainerLowest = White,
    surfaceContainerLow = Cream50,
    surfaceContainer = White,
    surfaceContainerHigh = Sand100,
    surfaceContainerHighest = Sand200,
)

internal val ShaterDarkColorScheme: ColorScheme = darkColorScheme(
    primary = Orange400,
    onPrimary = Cocoa950,
    primaryContainer = Orange400,
    onPrimaryContainer = Cocoa950,
    inversePrimary = Navy700,
    secondary = Orange400,
    onSecondary = Cocoa950,
    secondaryContainer = Umber900,
    onSecondaryContainer = Peach200,
    tertiary = Orange300,
    onTertiary = Cocoa950,
    tertiaryContainer = Midnight700,
    onTertiaryContainer = Frost50,
    background = Midnight950,
    onBackground = Frost50,
    surface = Midnight800,
    onSurface = Frost50,
    surfaceVariant = Midnight700,
    onSurfaceVariant = Steel300,
    surfaceTint = Orange400,
    inverseSurface = Frost50,
    inverseOnSurface = Midnight950,
    error = Coral300,
    onError = Maroon950,
    errorContainer = Oxblood900,
    onErrorContainer = Blush100,
    outline = Midnight600,
    outlineVariant = Midnight600,
    scrim = Scrim50,
    surfaceBright = Midnight700,
    surfaceDim = Midnight950,
    surfaceContainerLowest = Midnight950,
    surfaceContainerLow = Midnight950,
    surfaceContainer = Midnight800,
    surfaceContainerHigh = Midnight700,
    surfaceContainerHighest = Midnight600,
)

/**
 * Brand colors from the SHATER AI design that have no slot in Material 3's [ColorScheme].
 * Read them with `ShaterAITheme.extendedColors`.
 */
@Immutable
data class ShaterExtendedColors(
    /** "SHATER" half of the logo wordmark. */
    val brandShater: Color,
    /** "AI" half of the logo wordmark. */
    val brandAi: Color,
    /** Accent text for metadata such as "Today · 42 min". */
    val metaText: Color,
    /** Tinted shadow under the primary floating action button. */
    val fabShadow: Color,
)

internal val ShaterLightExtendedColors = ShaterExtendedColors(
    brandShater = Orange700,
    brandAi = Navy700,
    metaText = Orange800,
    fabShadow = NavyShadow30,
)

internal val ShaterDarkExtendedColors = ShaterExtendedColors(
    brandShater = Orange400,
    brandAi = Periwinkle300,
    metaText = Orange300,
    fabShadow = BlackShadow50,
)

internal val LocalShaterExtendedColors = staticCompositionLocalOf { ShaterLightExtendedColors }
