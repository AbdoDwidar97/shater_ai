package me.dwidar.shaterai.feature.local_data_source_manager.data

import kotlin.reflect.KClass

/**
 * Key/value store for small local values, backed by SharedPreferences. Features use this instead
 * of touching SharedPreferences directly. Supported types: String, Int, Long, Float, Boolean and
 * Set<String>.
 */
interface LocalDataSourceManager {

    /** Saves [value] under [key]; a null [value] removes the key. */
    fun <T> setValue(key: String, value: T)

    /** The value saved under [key] as [type], or null when nothing is saved. Prefer the reified [getValue]. */
    fun <T : Any> getValue(key: String, type: KClass<T>): T?

    fun remove(key: String)
}

/** `getValue<String>(KEY)` form of [LocalDataSourceManager.getValue]. */
inline fun <reified T : Any> LocalDataSourceManager.getValue(key: String): T? = getValue(key, T::class)
