package me.dwidar.shaterai.feature.app_settings.domain.usecase

import me.dwidar.shaterai.feature.app_settings.domain.repository.AppSettingsRepository
import javax.inject.Inject

/** Applies the saved theme mode and language; run once from the Application before any screen. */
class ApplySavedAppSettingsUseCase @Inject constructor(
    private val repository: AppSettingsRepository,
) {
    operator fun invoke() = repository.applySaved()
}
