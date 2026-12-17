package me.dwidar.shaterai.feature.app_settings

import me.dwidar.shaterai.feature.app_settings.domain.entity.AppLanguageEntity
import me.dwidar.shaterai.feature.app_settings.domain.entity.ThemeModeEntity
import me.dwidar.shaterai.feature.app_settings.domain.repository.AppSettingsRepository
import me.dwidar.shaterai.feature.app_settings.domain.usecase.GetAppLanguageUseCase
import me.dwidar.shaterai.feature.app_settings.domain.usecase.SetAppLanguageUseCase
import me.dwidar.shaterai.feature.app_settings.domain.usecase.SetThemeModeUseCase
import me.dwidar.shaterai.feature.app_settings.presentation.mvi.AppSettingsIntent
import me.dwidar.shaterai.feature.app_settings.presentation.mvi.AppSettingsViewModel
import me.dwidar.shaterai.testutil.MainDispatcherRule
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

private class FakeAppSettingsRepository(
    private var language: AppLanguageEntity = AppLanguageEntity.ENGLISH,
    private var themeMode: ThemeModeEntity = ThemeModeEntity.SYSTEM,
) : AppSettingsRepository {
    val languageCalls = mutableListOf<AppLanguageEntity>()
    val themeCalls = mutableListOf<ThemeModeEntity>()

    override fun getLanguage() = language
    override fun setLanguage(language: AppLanguageEntity) {
        this.language = language
        languageCalls += language
    }

    override fun getThemeMode() = themeMode
    override fun setThemeMode(mode: ThemeModeEntity) {
        themeMode = mode
        themeCalls += mode
    }

    override fun applySaved() = Unit
}

class AppSettingsViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakeAppSettingsRepository()
    private fun viewModel() = AppSettingsViewModel(
        getAppLanguage = GetAppLanguageUseCase(repository),
        setAppLanguage = SetAppLanguageUseCase(repository),
        setThemeMode = SetThemeModeUseCase(repository),
    )

    @Test
    fun `starts with the stored language and the sheet closed`() {
        val viewModel = AppSettingsViewModel(
            GetAppLanguageUseCase(FakeAppSettingsRepository(language = AppLanguageEntity.ARABIC)),
            SetAppLanguageUseCase(repository),
            SetThemeModeUseCase(repository),
        )

        assertEquals(AppLanguageEntity.ARABIC, viewModel.uiState.value.selectedLanguage)
        assertFalse(viewModel.uiState.value.isLanguageSheetVisible)
    }

    @Test
    fun `language sheet opens and closes`() {
        val viewModel = viewModel()

        viewModel.onIntent(AppSettingsIntent.OnLanguageClicked)
        assertTrue(viewModel.uiState.value.isLanguageSheetVisible)

        viewModel.onIntent(AppSettingsIntent.OnLanguageSheetDismissed)
        assertFalse(viewModel.uiState.value.isLanguageSheetVisible)
    }

    @Test
    fun `selecting a new language saves it and closes the sheet`() {
        val viewModel = viewModel()
        viewModel.onIntent(AppSettingsIntent.OnLanguageClicked)

        viewModel.onIntent(AppSettingsIntent.OnLanguageSelected(AppLanguageEntity.ARABIC))

        assertEquals(listOf(AppLanguageEntity.ARABIC), repository.languageCalls)
        assertEquals(AppLanguageEntity.ARABIC, viewModel.uiState.value.selectedLanguage)
        assertFalse(viewModel.uiState.value.isLanguageSheetVisible)
    }

    @Test
    fun `selecting the current language only closes the sheet`() {
        val viewModel = viewModel()
        viewModel.onIntent(AppSettingsIntent.OnLanguageClicked)

        viewModel.onIntent(AppSettingsIntent.OnLanguageSelected(AppLanguageEntity.ENGLISH))

        assertTrue(repository.languageCalls.isEmpty())
        assertFalse(viewModel.uiState.value.isLanguageSheetVisible)
    }

    @Test
    fun `theme toggle switches to the opposite of what is shown`() {
        val viewModel = viewModel()

        viewModel.onIntent(AppSettingsIntent.OnThemeToggleClicked(isDarkTheme = false))
        viewModel.onIntent(AppSettingsIntent.OnThemeToggleClicked(isDarkTheme = true))

        assertEquals(listOf(ThemeModeEntity.DARK, ThemeModeEntity.LIGHT), repository.themeCalls)
    }
}
