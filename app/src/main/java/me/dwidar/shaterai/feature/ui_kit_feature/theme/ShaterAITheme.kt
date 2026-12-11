package me.dwidar.shaterai.feature.ui_kit_feature.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

/**
 * SHATER AI app theme. Dynamic color is intentionally not supported so the brand palette from
 * the SHATER AI Claude Design project is always used.
 */
@Composable
fun ShaterAITheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) ShaterDarkColorScheme else ShaterLightColorScheme
    val extendedColors = if (darkTheme) ShaterDarkExtendedColors else ShaterLightExtendedColors

    CompositionLocalProvider(LocalShaterExtendedColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = ShaterTypography,
            shapes = ShaterShapes,
            content = content,
        )
    }
}

/** Access to SHATER AI tokens that Material 3's theme does not cover. */
object ShaterAITheme {
    val extendedColors: ShaterExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalShaterExtendedColors.current
}
