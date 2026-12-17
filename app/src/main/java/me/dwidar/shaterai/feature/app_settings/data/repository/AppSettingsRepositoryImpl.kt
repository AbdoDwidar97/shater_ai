package me.dwidar.shaterai.feature.app_settings.data.repository

import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import me.dwidar.shaterai.feature.app_settings.data.datasource.AppSettingsLocalDataSource
import me.dwidar.shaterai.feature.app_settings.domain.entity.AppLanguageEntity
import me.dwidar.shaterai.feature.app_settings.domain.entity.ThemeModeEntity
import me.dwidar.shaterai.feature.app_settings.domain.repository.AppSettingsRepository
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Saves every setting through the local data source (the single source of truth) and applies it through
 * [AppCompatDelegate], which recreates the visible activity so the new theme / locale shows.
 */
@Singleton
class AppSettingsRepositoryImpl @Inject constructor(
    private val localDataSource: AppSettingsLocalDataSource,
) : AppSettingsRepository {

    override fun getLanguage(): AppLanguageEntity {
        val saved = localDataSource.getLanguageTag()
        return AppLanguageEntity.fromTag(saved ?: Locale.getDefault().language)
    }

    override fun setLanguage(language: AppLanguageEntity) {
        localDataSource.setLanguageTag(language.tag)
        applyLanguage(language)
    }

    override fun getThemeMode(): ThemeModeEntity = ThemeModeEntity.fromName(localDataSource.getThemeModeName())

    override fun setThemeMode(mode: ThemeModeEntity) {
        localDataSource.setThemeModeName(mode.name)
        applyThemeMode(mode)
    }

    override fun applySaved() {
        applyThemeMode(getThemeMode())
        // Without a saved choice the device language is left alone.
        localDataSource.getLanguageTag()?.let { applyLanguage(AppLanguageEntity.fromTag(it)) }
    }

    private fun applyThemeMode(mode: ThemeModeEntity) {
        AppCompatDelegate.setDefaultNightMode(
            when (mode) {
                ThemeModeEntity.SYSTEM -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
                ThemeModeEntity.LIGHT -> AppCompatDelegate.MODE_NIGHT_NO
                ThemeModeEntity.DARK -> AppCompatDelegate.MODE_NIGHT_YES
            },
        )
    }

    private fun applyLanguage(language: AppLanguageEntity) {
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(language.tag))
    }
}
