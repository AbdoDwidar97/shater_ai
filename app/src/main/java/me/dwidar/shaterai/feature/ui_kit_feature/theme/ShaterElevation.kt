package me.dwidar.shaterai.feature.ui_kit_feature.theme

import androidx.compose.ui.unit.dp

/**
 * Elevation tokens from the SHATER AI design. Cards and sheets are flat and separated by a
 * 1.dp `outline` border; only the primary FAB casts a shadow (`0 6px 16px`, tinted with
 * `ShaterAITheme.extendedColors.fabShadow`).
 */
object ShaterElevation {
    val Card = 0.dp
    val CardBorder = 1.dp
    val Sheet = 0.dp
    val FabShadowBlur = 16.dp
    val FabShadowOffsetY = 6.dp
}
