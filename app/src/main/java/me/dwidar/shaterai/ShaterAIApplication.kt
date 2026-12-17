package me.dwidar.shaterai

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import me.dwidar.shaterai.feature.app_settings.domain.usecase.ApplySavedAppSettingsUseCase
import javax.inject.Inject

@HiltAndroidApp
class ShaterAIApplication : Application() {

    @Inject
    lateinit var applySavedAppSettings: ApplySavedAppSettingsUseCase

    override fun onCreate() {
        super.onCreate()
        // Apply the saved theme mode and language before any activity starts.
        applySavedAppSettings()
    }
}
