package me.dwidar.shaterai.feature.local_data_source_manager.data

import android.content.SharedPreferences
import androidx.core.content.edit
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.reflect.KClass

/** [LocalDataSourceManager] over one SharedPreferences file. */
@Singleton
class LocalDataSourceManagerImpl @Inject constructor(
    private val preferences: SharedPreferences,
) : LocalDataSourceManager {

    override fun <T> setValue(key: String, value: T) {
        preferences.edit {
            when (value) {
                null -> remove(key)
                is String -> putString(key, value)
                is Int -> putInt(key, value)
                is Long -> putLong(key, value)
                is Float -> putFloat(key, value)
                is Boolean -> putBoolean(key, value)
                is Set<*> -> {
                    require(value.all { it is String }) { "Only Set<String> can be stored" }
                    @Suppress("UNCHECKED_CAST")
                    putStringSet(key, value as Set<String>)
                }
                else -> throw IllegalArgumentException("Unsupported type: ${value::class.qualifiedName}")
            }
        }
    }

    @Suppress("UNCHECKED_CAST")
    override fun <T : Any> getValue(key: String, type: KClass<T>): T? {
        if (!preferences.contains(key)) return null
        val value: Any? = when (type) {
            String::class -> preferences.getString(key, null)
            Int::class -> preferences.getInt(key, 0)
            Long::class -> preferences.getLong(key, 0L)
            Float::class -> preferences.getFloat(key, 0f)
            Boolean::class -> preferences.getBoolean(key, false)
            Set::class -> preferences.getStringSet(key, null)
            else -> throw IllegalArgumentException("Unsupported type: ${type.qualifiedName}")
        }
        return value as T?
    }

    override fun remove(key: String) {
        preferences.edit { remove(key) }
    }

    companion object {
        const val PREFERENCES_NAME = "shater_ai_preferences"
    }
}
