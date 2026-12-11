package me.dwidar.shaterai.feature.ui_kit_feature.theme

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * Design-system sheet showing the SHATER AI palette, logo and type scale for the current theme.
 * Used to compare the Compose theme against the Claude Design screens.
 */
@Composable
fun ShaterThemePreview(modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    val extended = ShaterAITheme.extendedColors
    val typography = MaterialTheme.typography

    val swatches = listOf(
        "background" to colors.background,
        "surface" to colors.surface,
        "surfaceVariant" to colors.surfaceVariant,
        "outline" to colors.outline,
        "onSurface" to colors.onSurface,
        "onSurfaceVariant" to colors.onSurfaceVariant,
        "primary" to colors.primary,
        "secondary" to colors.secondary,
        "secondaryContainer" to colors.secondaryContainer,
        "errorContainer" to colors.errorContainer,
        "metaText" to extended.metaText,
        "brandAi" to extended.brandAi,
    )

    Column(
        modifier = modifier
            .background(colors.background)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(color = extended.brandShater)) { append("SHATER") }
                append(" ")
                withStyle(SpanStyle(color = extended.brandAi)) { append("AI") }
            },
            style = ShaterBrandLogoTextStyle,
        )

        swatches.chunked(3).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                row.forEach { (name, color) -> Swatch(name = name, color = color) }
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("42:18", style = typography.displayLarge, color = colors.onBackground)
            Text("Screen title", style = typography.headlineSmall, color = colors.onBackground)
            Text("Sheet title", style = typography.titleLarge, color = colors.onBackground)
            Text("Product Roadmap Sync", style = typography.titleMedium, color = colors.onBackground)
            Text(
                "Q1 priorities agreed, launch moved to March 4 and owners assigned.",
                style = typography.bodyMedium,
                color = colors.onSurfaceVariant,
            )
            Text("All meetings · 6", style = typography.labelMedium, color = colors.onSurfaceVariant)
            Text("Today · 42 min", style = typography.labelSmall, color = extended.metaText)
            Text("New meeting", style = typography.labelLarge, color = colors.primary)
        }
    }
}

@Composable
private fun Swatch(name: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(width = 96.dp, height = 40.dp)
                .background(color, MaterialTheme.shapes.small)
                .border(1.dp, MaterialTheme.colorScheme.outline, MaterialTheme.shapes.small),
        )
        Text(
            text = name,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(top = 4.dp),
        )
    }
}

@Preview(name = "Light", showBackground = true, widthDp = 360)
@Preview(name = "Dark", showBackground = true, widthDp = 360, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun ShaterThemePreviewPreview() {
    ShaterAITheme {
        ShaterThemePreview(modifier = Modifier.fillMaxWidth())
    }
}
