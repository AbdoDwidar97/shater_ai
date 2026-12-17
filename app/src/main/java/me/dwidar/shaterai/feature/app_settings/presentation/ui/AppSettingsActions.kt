package me.dwidar.shaterai.feature.app_settings.presentation.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import me.dwidar.shaterai.feature.app_settings.presentation.mvi.AppSettingsViewModel

/**
 * The one theme + language widget for the whole app. Put it in the actions slot of
 * [me.dwidar.shaterai.feature.ui_kit_feature.components.ShaterTopAppBar] on every screen.
 */
@Composable
fun AppSettingsActions(
    modifier: Modifier = Modifier,
    viewModel: AppSettingsViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    AppSettingsActionsContent(
        state = state,
        isDarkTheme = isSystemInDarkTheme(),
        onIntent = viewModel::onIntent,
        modifier = modifier,
    )
}
