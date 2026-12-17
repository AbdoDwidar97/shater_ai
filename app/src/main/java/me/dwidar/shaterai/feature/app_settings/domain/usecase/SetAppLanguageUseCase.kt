package me.dwidar.shaterai.feature.app_settings.domain.usecase

import me.dwidar.shaterai.feature.app_settings.domain.entity.AppLanguageEntity
import me.dwidar.shaterai.feature.app_settings.domain.repository.AppSettingsRepository
import javax.inject.Inject

class SetAppLanguageUseCase @Inject constructor(
    private val repository: AppSettingsRepository,
) {
    operator fun invoke(language: AppLanguageEntity) = repository.setLanguage(language)
}
