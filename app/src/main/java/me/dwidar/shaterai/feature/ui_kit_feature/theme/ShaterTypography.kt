package me.dwidar.shaterai.feature.ui_kit_feature.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import me.dwidar.shaterai.R

/** UI text font: every screen, label and body text in the SHATER AI design. */
val ManropeFontFamily = FontFamily(
    Font(R.font.manrope_regular, FontWeight.Normal),
    Font(R.font.manrope_medium, FontWeight.Medium),
    Font(R.font.manrope_semibold, FontWeight.SemiBold),
    Font(R.font.manrope_bold, FontWeight.Bold),
    Font(R.font.manrope_extrabold, FontWeight.ExtraBold),
)

/** Logo wordmark font. */
val MontserratFontFamily = FontFamily(
    Font(R.font.montserrat_bold, FontWeight.Bold),
    Font(R.font.montserrat_extrabold, FontWeight.ExtraBold),
)

private fun manrope(size: Float, weight: FontWeight, lineHeight: Float = 1.35f) = TextStyle(
    fontFamily = ManropeFontFamily,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = (size * lineHeight).sp,
    letterSpacing = 0.sp,
)

internal val ShaterTypography = Typography(
    displayLarge = manrope(52f, FontWeight.ExtraBold, lineHeight = 1.1f),  // recording timer
    displayMedium = manrope(40f, FontWeight.ExtraBold, lineHeight = 1.15f),
    displaySmall = manrope(32f, FontWeight.ExtraBold, lineHeight = 1.2f),
    headlineLarge = manrope(28f, FontWeight.ExtraBold, lineHeight = 1.25f),
    headlineMedium = manrope(22f, FontWeight.ExtraBold, lineHeight = 1.3f),
    headlineSmall = manrope(19f, FontWeight.Bold),                          // screen titles
    titleLarge = manrope(18f, FontWeight.ExtraBold),                        // sheet / section title
    titleMedium = manrope(16f, FontWeight.Bold),                            // card title, list rows
    titleSmall = manrope(14.5f, FontWeight.Bold),                           // sub-section headings
    bodyLarge = manrope(16f, FontWeight.Normal, lineHeight = 1.5f),         // transcript, chat
    bodyMedium = manrope(13.5f, FontWeight.Normal, lineHeight = 1.5f),      // card summaries
    bodySmall = manrope(13f, FontWeight.Normal, lineHeight = 1.5f),
    labelLarge = manrope(15f, FontWeight.Bold),                             // FAB, buttons
    labelMedium = manrope(13f, FontWeight.SemiBold),                        // "All meetings · 6"
    labelSmall = manrope(12f, FontWeight.SemiBold),                         // meta "Today · 42 min"
)

/** "SHATER AI" wordmark: Montserrat ExtraBold 23sp, letter spacing 0.5px. */
val ShaterBrandLogoTextStyle = TextStyle(
    fontFamily = MontserratFontFamily,
    fontWeight = FontWeight.ExtraBold,
    fontSize = 23.sp,
    lineHeight = 1.em,
    letterSpacing = 0.5.sp,
)
