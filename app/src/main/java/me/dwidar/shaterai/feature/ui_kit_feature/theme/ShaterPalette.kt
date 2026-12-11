package me.dwidar.shaterai.feature.ui_kit_feature.theme

import androidx.compose.ui.graphics.Color

/*
 * Raw SHATER AI color tokens, taken from the SHATER AI Claude Design project.
 * Do not use these directly in UI code: read them through MaterialTheme.colorScheme
 * or ShaterAITheme.extendedColors so light and dark themes stay in sync.
 */

// region Light
internal val Cream50 = Color(0xFFFBF8F5)          // background
internal val White = Color(0xFFFFFFFF)            // surface, onPrimary
internal val Ink900 = Color(0xFF1A1F2B)           // onBackground / onSurface
internal val Slate600 = Color(0xFF5B6270)         // onSurfaceVariant
internal val Sand200 = Color(0xFFE8DDD3)          // outline, dividers
internal val Sand100 = Color(0xFFF6E7DC)          // chips, tonal buttons, selected row
internal val Navy700 = Color(0xFF1F3864)          // primary (FAB, send, focus)
internal val Orange700 = Color(0xFFC55A11)        // brand orange (record, progress, logo "SHATER")
internal val Orange800 = Color(0xFFA94A0C)        // meta text (date · duration)
internal val Peach100 = Color(0xFFFBE3D2)         // secondaryContainer (meeting avatar)
internal val Rust900 = Color(0xFF7A3207)          // onSecondaryContainer
internal val Rose100 = Color(0xFFFAD9D6)          // errorContainer (end recording)
internal val Maroon950 = Color(0xFF410E0B)        // onErrorContainer
internal val Red600 = Color(0xFFBA1A1A)           // error (M3 baseline, not shown in design)
// endregion

// region Dark
internal val Midnight950 = Color(0xFF0F1626)      // background
internal val Midnight800 = Color(0xFF18223A)      // surface (cards, sheets)
internal val Midnight700 = Color(0xFF243152)      // chips, tonal buttons, selected row
internal val Midnight600 = Color(0xFF2B3857)      // outline, dividers
internal val Frost50 = Color(0xFFEEF1F7)          // onBackground / onSurface
internal val Steel300 = Color(0xFFA3AEC6)         // onSurfaceVariant
internal val Orange400 = Color(0xFFF28C4E)        // primary & brand orange in dark
internal val Orange300 = Color(0xFFF6A06B)        // meta text (date · duration)
internal val Cocoa950 = Color(0xFF2B1100)         // onPrimary
internal val Umber900 = Color(0xFF4A2410)         // secondaryContainer
internal val Peach200 = Color(0xFFFFD9C0)         // onSecondaryContainer
internal val Oxblood900 = Color(0xFF5C1A15)       // errorContainer
internal val Blush100 = Color(0xFFFFDAD6)         // onErrorContainer
internal val Periwinkle300 = Color(0xFF9FB6E8)    // logo "AI"
internal val Coral300 = Color(0xFFFFB4AB)         // error (M3 baseline, not shown in design)
// endregion

// region Shared
internal val Scrim50 = Color(0x80000000)          // sheet backdrop rgba(0,0,0,.5)
internal val NavyShadow30 = Color(0x4D1F3864)     // FAB shadow rgba(31,56,100,.30)
internal val BlackShadow50 = Color(0x80000000)    // FAB shadow rgba(0,0,0,.5)
// endregion
