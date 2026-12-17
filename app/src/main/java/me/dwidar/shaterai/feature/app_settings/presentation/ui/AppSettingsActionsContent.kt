package me.dwidar.shaterai.feature.app_settings.presentation.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import me.dwidar.shaterai.feature.app_settings.domain.entity.AppLanguageEntity
import me.dwidar.shaterai.feature.app_settings.presentation.mvi.AppSettingsIntent
import me.dwidar.shaterai.feature.app_settings.presentation.mvi.AppSettingsState
import me.dwidar.shaterai.feature.app_settings.presentation.ui.components.LanguageButton
import me.dwidar.shaterai.feature.app_settings.presentation.ui.components.LanguageSheet
import me.dwidar.shaterai.feature.app_settings.presentation.ui.components.ThemeToggleButton
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterAITheme

/** Stateless theme + language actions for the top app bar (plus the language sheet when open). */
@Composable
fun AppSettingsActionsContent(
    state: AppSettingsState,
    isDarkTheme: Boolean,
    onIntent: (AppSettingsIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        LanguageButton(onClick = { onIntent(AppSettingsIntent.OnLanguageClicked) })
        ThemeToggleButton(
            isDarkTheme = isDarkTheme,
            onClick = { onIntent(AppSettingsIntent.OnThemeToggleClicked(isDarkTheme)) },
        )
    }
    if (state.isLanguageSheetVisible) {
        LanguageSheet(
            selected = state.selectedLanguage,
            onSelect = { onIntent(AppSettingsIntent.OnLanguageSelected(it)) },
            onDismiss = { onIntent(AppSettingsIntent.OnLanguageSheetDismissed) },
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AppSettingsActionsContentLightPreview() {
    ShaterAITheme(darkTheme = false) {
        AppSettingsActionsContent(state = AppSettingsState(), isDarkTheme = false, onIntent = {})
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F1626)
@Composable
private fun AppSettingsActionsContentDarkPreview() {
    ShaterAITheme(darkTheme = true) {
        AppSettingsActionsContent(state = AppSettingsState(), isDarkTheme = true, onIntent = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun AppSettingsActionsContentSheetPreview() {
    ShaterAITheme(darkTheme = false) {
        AppSettingsActionsContent(
            state = AppSettingsState(selectedLanguage = AppLanguageEntity.ARABIC, isLanguageSheetVisible = true),
            isDarkTheme = false,
            onIntent = {},
        )
    }
}
