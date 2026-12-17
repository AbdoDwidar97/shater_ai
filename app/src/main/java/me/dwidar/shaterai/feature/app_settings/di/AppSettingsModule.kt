package me.dwidar.shaterai.feature.app_settings.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import me.dwidar.shaterai.feature.app_settings.data.repository.AppSettingsRepositoryImpl
import me.dwidar.shaterai.feature.app_settings.domain.repository.AppSettingsRepository

@Module
@InstallIn(SingletonComponent::class)
abstract class AppSettingsModule {

    @Binds
    abstract fun bindAppSettingsRepository(impl: AppSettingsRepositoryImpl): AppSettingsRepository
}
