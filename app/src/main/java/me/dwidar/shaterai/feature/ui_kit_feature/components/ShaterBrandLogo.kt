package me.dwidar.shaterai.feature.ui_kit_feature.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterAITheme
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterBrandLogoTextStyle

/** The "SHATER AI" wordmark. It stays left-to-right in RTL layouts, exactly as in the design. */
@Composable
fun ShaterBrandLogo(modifier: Modifier = Modifier) {
    val colors = ShaterAITheme.extendedColors
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(color = colors.brandShater)) { append("SHATER") }
                append(" ")
                withStyle(SpanStyle(color = colors.brandAi)) { append("AI") }
            },
            style = ShaterBrandLogoTextStyle,
            maxLines = 1,
            softWrap = false,
            modifier = modifier.clearAndSetSemantics { contentDescription = "Shater AI" },
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ShaterBrandLogoPreview() {
    ShaterAITheme(darkTheme = false) {
        ShaterBrandLogo(modifier = Modifier.padding(20.dp))
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F1626)
@Composable
private fun ShaterBrandLogoDarkPreview() {
    ShaterAITheme(darkTheme = true) {
        ShaterBrandLogo(modifier = Modifier.padding(20.dp))
    }
}
