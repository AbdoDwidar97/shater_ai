package me.dwidar.shaterai.feature.app_settings.data.datasource

import me.dwidar.shaterai.feature.local_data_source_manager.data.LocalDataSourceManager
import me.dwidar.shaterai.feature.local_data_source_manager.data.getValue
import javax.inject.Inject
import javax.inject.Singleton

/** Local store for the theme mode and the language tag, kept through [LocalDataSourceManager]. */
@Singleton
class AppSettingsLocalDataSource @Inject constructor(
    private val localDataSourceManager: LocalDataSourceManager,
) {
    /** The saved theme mode name, or null when the user never chose one. */
    fun getThemeModeName(): String? = localDataSourceManager.getValue<String>(KEY_THEME_MODE)

    fun setThemeModeName(name: String) = localDataSourceManager.setValue(KEY_THEME_MODE, name)

    /** The saved language tag, or null when the user never chose one. */
    fun getLanguageTag(): String? = localDataSourceManager.getValue<String>(KEY_LANGUAGE)

    fun setLanguageTag(tag: String) = localDataSourceManager.setValue(KEY_LANGUAGE, tag)

    private companion object {
        const val KEY_THEME_MODE = "theme_mode"
        const val KEY_LANGUAGE = "app_language"
    }
}
