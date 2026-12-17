package me.dwidar.shaterai.testutil

import me.dwidar.shaterai.feature.local_data_source_manager.data.LocalDataSourceManager
import kotlin.reflect.KClass

/** Map-backed [LocalDataSourceManager] for unit tests. */
class FakeLocalDataSourceManager : LocalDataSourceManager {
    val values = mutableMapOf<String, Any>()

    override fun <T> setValue(key: String, value: T) {
        if (value == null) values.remove(key) else values[key] = value
    }

    @Suppress("UNCHECKED_CAST")
    override fun <T : Any> getValue(key: String, type: KClass<T>): T? = values[key] as T?

    override fun remove(key: String) {
        values.remove(key)
    }
}
