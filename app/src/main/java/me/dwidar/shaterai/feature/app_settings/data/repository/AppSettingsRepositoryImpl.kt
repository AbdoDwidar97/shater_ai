package me.dwidar.shaterai.feature.app_settings.data.repository

import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import me.dwidar.shaterai.feature.app_settings.data.datasource.AppSettingsLocalDataSource
import me.dwidar.shaterai.feature.app_settings.domain.model.AppLanguage
import me.dwidar.shaterai.feature.app_settings.domain.model.ThemeMode
import me.dwidar.shaterai.feature.app_settings.domain.repository.AppSettingsRepository
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Saves every setting to SharedPreferences (the single source of truth) and applies it through
 * [AppCompatDelegate], which recreates the visible activity so the new theme / locale shows.
 */
@Singleton
class AppSettingsRepositoryImpl @Inject constructor(
    private val localDataSource: AppSettingsLocalDataSource,
) : AppSettingsRepository {

    override fun getLanguage(): AppLanguage {
        val saved = localDataSource.getLanguageTag()
        return AppLanguage.fromTag(saved ?: Locale.getDefault().language)
    }

    override fun setLanguage(language: AppLanguage) {
        localDataSource.setLanguageTag(language.tag)
        applyLanguage(language)
    }

    override fun getThemeMode(): ThemeMode = ThemeMode.fromName(localDataSource.getThemeModeName())

    override fun setThemeMode(mode: ThemeMode) {
        localDataSource.setThemeModeName(mode.name)
        applyThemeMode(mode)
    }

    override fun applySaved() {
        applyThemeMode(getThemeMode())
        // Without a saved choice the device language is left alone.
        localDataSource.getLanguageTag()?.let { applyLanguage(AppLanguage.fromTag(it)) }
    }

    private fun applyThemeMode(mode: ThemeMode) {
        AppCompatDelegate.setDefaultNightMode(
            when (mode) {
                ThemeMode.SYSTEM -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
                ThemeMode.LIGHT -> AppCompatDelegate.MODE_NIGHT_NO
                ThemeMode.DARK -> AppCompatDelegate.MODE_NIGHT_YES
            },
        )
    }

    private fun applyLanguage(language: AppLanguage) {
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(language.tag))
    }
}
