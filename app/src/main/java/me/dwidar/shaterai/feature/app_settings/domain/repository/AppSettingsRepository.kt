package me.dwidar.shaterai.feature.app_settings.domain.repository

import me.dwidar.shaterai.feature.app_settings.domain.model.AppLanguage
import me.dwidar.shaterai.feature.app_settings.domain.model.ThemeMode

/** Port for the app-wide settings (theme mode and language). */
interface AppSettingsRepository {
    /** The language in use: the saved choice, or the device language when none was saved. */
    fun getLanguage(): AppLanguage

    /** Saves [language] and applies it to the running app. */
    fun setLanguage(language: AppLanguage)

    fun getThemeMode(): ThemeMode

    /** Saves [mode] and applies it to the running app. */
    fun setThemeMode(mode: ThemeMode)

    /** Re-applies the saved theme mode and language. Called once at app start. */
    fun applySaved()
}
