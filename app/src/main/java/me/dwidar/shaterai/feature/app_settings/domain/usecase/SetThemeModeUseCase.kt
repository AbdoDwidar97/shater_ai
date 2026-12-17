package me.dwidar.shaterai.feature.app_settings.domain.usecase

import me.dwidar.shaterai.feature.app_settings.domain.model.ThemeMode
import me.dwidar.shaterai.feature.app_settings.domain.repository.AppSettingsRepository
import javax.inject.Inject

class SetThemeModeUseCase @Inject constructor(
    private val repository: AppSettingsRepository,
) {
    operator fun invoke(mode: ThemeMode) = repository.setThemeMode(mode)
}
