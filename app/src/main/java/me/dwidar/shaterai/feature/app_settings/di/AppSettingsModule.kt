package me.dwidar.shaterai.feature.app_settings.di

import android.content.Context
import android.content.SharedPreferences
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import me.dwidar.shaterai.feature.app_settings.data.datasource.AppSettingsLocalDataSource
import me.dwidar.shaterai.feature.app_settings.data.repository.AppSettingsRepositoryImpl
import me.dwidar.shaterai.feature.app_settings.domain.repository.AppSettingsRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppSettingsModule {

    @Binds
    abstract fun bindAppSettingsRepository(impl: AppSettingsRepositoryImpl): AppSettingsRepository

    companion object {
        @Provides
        @Singleton
        fun provideAppSettingsPreferences(@ApplicationContext context: Context): SharedPreferences =
            context.getSharedPreferences(AppSettingsLocalDataSource.PREFERENCES_NAME, Context.MODE_PRIVATE)
    }
}
