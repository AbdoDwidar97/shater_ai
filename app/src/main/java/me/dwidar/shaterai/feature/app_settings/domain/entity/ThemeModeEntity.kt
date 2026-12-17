package me.dwidar.shaterai.feature.app_settings.domain.entity

/** The user's chosen color theme. [SYSTEM] follows the device setting. */
enum class ThemeModeEntity {
    SYSTEM,
    LIGHT,
    DARK;

    companion object {
        fun fromName(name: String?): ThemeModeEntity = entries.firstOrNull { it.name == name } ?: SYSTEM
    }
}
