package me.dwidar.shaterai.feature.app_settings.domain.model

/** The user's chosen color theme. [SYSTEM] follows the device setting. */
enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK;

    companion object {
        fun fromName(name: String?): ThemeMode = entries.firstOrNull { it.name == name } ?: SYSTEM
    }
}
