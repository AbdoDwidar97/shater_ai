package me.dwidar.shaterai.feature.app_settings.data.datasource

import android.content.SharedPreferences
import androidx.core.content.edit
import javax.inject.Inject
import javax.inject.Singleton

/** SharedPreferences-backed store for the theme mode and the language tag. */
@Singleton
class AppSettingsLocalDataSource @Inject constructor(
    private val preferences: SharedPreferences,
) {
    /** The saved theme mode name, or null when the user never chose one. */
    fun getThemeModeName(): String? = preferences.getString(KEY_THEME_MODE, null)

    fun setThemeModeName(name: String) = preferences.edit { putString(KEY_THEME_MODE, name) }

    /** The saved language tag, or null when the user never chose one. */
    fun getLanguageTag(): String? = preferences.getString(KEY_LANGUAGE, null)

    fun setLanguageTag(tag: String) = preferences.edit { putString(KEY_LANGUAGE, tag) }

    companion object {
        const val PREFERENCES_NAME = "shater_app_settings"
        private const val KEY_THEME_MODE = "theme_mode"
        private const val KEY_LANGUAGE = "app_language"
    }
}
