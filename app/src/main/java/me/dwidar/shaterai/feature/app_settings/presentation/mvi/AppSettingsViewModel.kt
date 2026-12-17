package me.dwidar.shaterai.feature.app_settings.presentation.mvi

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import me.dwidar.shaterai.feature.app_settings.domain.entity.ThemeModeEntity
import me.dwidar.shaterai.feature.app_settings.domain.usecase.GetAppLanguageUseCase
import me.dwidar.shaterai.feature.app_settings.domain.usecase.SetAppLanguageUseCase
import me.dwidar.shaterai.feature.app_settings.domain.usecase.SetThemeModeUseCase
import javax.inject.Inject

@HiltViewModel
class AppSettingsViewModel @Inject constructor(
    getAppLanguage: GetAppLanguageUseCase,
    private val setAppLanguage: SetAppLanguageUseCase,
    private val setThemeMode: SetThemeModeUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(AppSettingsState(selectedLanguage = getAppLanguage()))
    val uiState: StateFlow<AppSettingsState> = _uiState.asStateFlow()

    fun onIntent(intent: AppSettingsIntent) {
        when (intent) {
            is AppSettingsIntent.OnThemeToggleClicked ->
                setThemeMode(if (intent.isDarkTheme) ThemeModeEntity.LIGHT else ThemeModeEntity.DARK)

            AppSettingsIntent.OnLanguageClicked ->
                _uiState.update { it.copy(isLanguageSheetVisible = true) }

            AppSettingsIntent.OnLanguageSheetDismissed ->
                _uiState.update { it.copy(isLanguageSheetVisible = false) }

            is AppSettingsIntent.OnLanguageSelected -> {
                val changed = intent.language != _uiState.value.selectedLanguage
                _uiState.update { it.copy(isLanguageSheetVisible = false, selectedLanguage = intent.language) }
                if (changed) setAppLanguage(intent.language)
            }
        }
    }
}
