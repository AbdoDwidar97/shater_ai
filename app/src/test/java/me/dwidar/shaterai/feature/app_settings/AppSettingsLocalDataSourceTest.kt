package me.dwidar.shaterai.feature.app_settings

import me.dwidar.shaterai.feature.app_settings.data.datasource.AppSettingsLocalDataSource
import me.dwidar.shaterai.testutil.FakeLocalDataSourceManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AppSettingsLocalDataSourceTest {

    private val manager = FakeLocalDataSourceManager()
    private val dataSource = AppSettingsLocalDataSource(manager)

    @Test
    fun `nothing is saved at first`() {
        assertNull(dataSource.getThemeModeName())
        assertNull(dataSource.getLanguageTag())
    }

    @Test
    fun `theme mode name round-trips`() {
        dataSource.setThemeModeName("DARK")

        assertEquals("DARK", dataSource.getThemeModeName())
    }

    @Test
    fun `language tag round-trips`() {
        dataSource.setLanguageTag("ar")

        assertEquals("ar", dataSource.getLanguageTag())
    }

    @Test
    fun `theme and language are stored under separate keys`() {
        dataSource.setThemeModeName("LIGHT")
        dataSource.setLanguageTag("en")

        assertEquals(2, manager.values.size)
    }
}
