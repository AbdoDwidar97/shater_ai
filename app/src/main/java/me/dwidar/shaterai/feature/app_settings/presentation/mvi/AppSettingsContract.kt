package me.dwidar.shaterai.feature.app_settings.presentation.mvi

import androidx.compose.runtime.Immutable
import me.dwidar.shaterai.feature.app_settings.domain.entity.AppLanguageEntity

@Immutable
data class AppSettingsState(
    val selectedLanguage: AppLanguageEntity = AppLanguageEntity.ENGLISH,
    val isLanguageSheetVisible: Boolean = false,
)

/**
 * No effects are needed: changing the theme or language recreates the activity through
 * AppCompat, so the new values show without a one-off event.
 */
sealed interface AppSettingsIntent {
    /** [isDarkTheme] is what the user currently sees; the toggle switches to the opposite. */
    data class OnThemeToggleClicked(val isDarkTheme: Boolean) : AppSettingsIntent
    data object OnLanguageClicked : AppSettingsIntent
    data object OnLanguageSheetDismissed : AppSettingsIntent
    data class OnLanguageSelected(val language: AppLanguageEntity) : AppSettingsIntent
}
