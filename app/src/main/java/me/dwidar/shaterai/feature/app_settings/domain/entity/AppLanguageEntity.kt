package me.dwidar.shaterai.feature.app_settings.domain.entity

/** Languages the app is translated into. [tag] is the BCP 47 language tag. */
enum class AppLanguageEntity(val tag: String) {
    ENGLISH("en"),
    ARABIC("ar");

    companion object {
        /** Maps a language tag (e.g. "ar" or "ar-EG") to a supported language, English by default. */
        fun fromTag(tag: String?): AppLanguageEntity =
            entries.firstOrNull { tag != null && tag.substringBefore('-').equals(it.tag, ignoreCase = true) }
                ?: ENGLISH
    }
}
