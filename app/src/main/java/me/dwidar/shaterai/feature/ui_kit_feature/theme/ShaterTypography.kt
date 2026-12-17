package me.dwidar.shaterai.feature.ui_kit_feature.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import me.dwidar.shaterai.R

/** UI text font for English: every screen, label and body text in the SHATER AI design. */
val ManropeFontFamily = FontFamily(
    Font(R.font.manrope_regular, FontWeight.Normal),
    Font(R.font.manrope_medium, FontWeight.Medium),
    Font(R.font.manrope_semibold, FontWeight.SemiBold),
    Font(R.font.manrope_bold, FontWeight.Bold),
    Font(R.font.manrope_extrabold, FontWeight.ExtraBold),
)

/**
 * UI text font for Arabic: the Arabic screens in the SHATER AI design use Cairo 400-800.
 * Bundled as one variable font; the weight axis is applied on API 26+ (older devices render
 * the font's default weight).
 */
@OptIn(ExperimentalTextApi::class)
val CairoFontFamily = FontFamily(
    cairoFont(FontWeight.Normal),
    cairoFont(FontWeight.Medium),
    cairoFont(FontWeight.SemiBold),
    cairoFont(FontWeight.Bold),
    cairoFont(FontWeight.ExtraBold),
)

@OptIn(ExperimentalTextApi::class)
private fun cairoFont(weight: FontWeight) = Font(
    resId = R.font.cairo_variable,
    weight = weight,
    variationSettings = FontVariation.Settings(FontVariation.weight(weight.weight)),
)

/** Logo wordmark font. */
val MontserratFontFamily = FontFamily(
    Font(R.font.montserrat_bold, FontWeight.Bold),
    Font(R.font.montserrat_extrabold, FontWeight.ExtraBold),
)

/** The SHATER AI type scale for the given UI [fontFamily] (Manrope for English, Cairo for Arabic). */
internal fun shaterTypography(fontFamily: FontFamily): Typography {
    fun style(size: Float, weight: FontWeight, lineHeight: Float = 1.35f) = TextStyle(
        fontFamily = fontFamily,
        fontWeight = weight,
        fontSize = size.sp,
        lineHeight = (size * lineHeight).sp,
        letterSpacing = 0.sp,
    )

    return Typography(
        displayLarge = style(52f, FontWeight.ExtraBold, lineHeight = 1.1f),  // recording timer
        displayMedium = style(40f, FontWeight.ExtraBold, lineHeight = 1.15f),
        displaySmall = style(32f, FontWeight.ExtraBold, lineHeight = 1.2f),
        headlineLarge = style(28f, FontWeight.ExtraBold, lineHeight = 1.25f),
        headlineMedium = style(22f, FontWeight.ExtraBold, lineHeight = 1.3f),
        headlineSmall = style(19f, FontWeight.Bold),                          // screen titles
        titleLarge = style(18f, FontWeight.ExtraBold),                        // sheet / section title
        titleMedium = style(16f, FontWeight.Bold),                            // card title, list rows
        titleSmall = style(14.5f, FontWeight.Bold),                           // sub-section headings
        bodyLarge = style(16f, FontWeight.Normal, lineHeight = 1.5f),         // transcript, chat
        bodyMedium = style(13.5f, FontWeight.Normal, lineHeight = 1.5f),      // card summaries
        bodySmall = style(13f, FontWeight.Normal, lineHeight = 1.5f),
        labelLarge = style(15f, FontWeight.Bold),                             // FAB, buttons
        labelMedium = style(13f, FontWeight.SemiBold),                        // "All meetings · 6"
        labelSmall = style(12f, FontWeight.SemiBold),                         // meta "Today · 42 min"
    )
}

internal val ShaterTypography = shaterTypography(ManropeFontFamily)
internal val ShaterArabicTypography = shaterTypography(CairoFontFamily)

/** "SHATER AI" wordmark: Montserrat ExtraBold 23sp, letter spacing 0.5px. */
val ShaterBrandLogoTextStyle = TextStyle(
    fontFamily = MontserratFontFamily,
    fontWeight = FontWeight.ExtraBold,
    fontSize = 23.sp,
    lineHeight = 1.em,
    letterSpacing = 0.5.sp,
)
