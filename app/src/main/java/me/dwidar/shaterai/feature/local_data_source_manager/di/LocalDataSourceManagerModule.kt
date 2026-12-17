package me.dwidar.shaterai.feature.local_data_source_manager.di

import android.content.Context
import android.content.SharedPreferences
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import me.dwidar.shaterai.feature.local_data_source_manager.data.LocalDataSourceManager
import me.dwidar.shaterai.feature.local_data_source_manager.data.LocalDataSourceManagerImpl
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class LocalDataSourceManagerModule {

    @Binds
    abstract fun bindLocalDataSourceManager(impl: LocalDataSourceManagerImpl): LocalDataSourceManager

    companion object {
        @Provides
        @Singleton
        fun provideSharedPreferences(@ApplicationContext context: Context): SharedPreferences =
            context.getSharedPreferences(LocalDataSourceManagerImpl.PREFERENCES_NAME, Context.MODE_PRIVATE)
    }
}
