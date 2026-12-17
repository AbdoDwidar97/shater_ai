package me.dwidar.shaterai.feature.meetings.presentation.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import me.dwidar.shaterai.R
import me.dwidar.shaterai.feature.app_settings.domain.entity.AppLanguageEntity
import me.dwidar.shaterai.feature.app_settings.presentation.mvi.AppSettingsState
import me.dwidar.shaterai.feature.app_settings.presentation.ui.AppSettingsActionsContent
import me.dwidar.shaterai.feature.meetings.presentation.mvi.MeetingsIntent
import me.dwidar.shaterai.feature.meetings.presentation.mvi.MeetingsState
import me.dwidar.shaterai.feature.meetings.presentation.ui.components.MeetingsEmptyState
import me.dwidar.shaterai.feature.meetings.presentation.ui.components.MeetingsList
import me.dwidar.shaterai.feature.meetings.presentation.ui.components.MeetingsLoadingShimmer
import me.dwidar.shaterai.feature.meetings.presentation.ui.components.MeetingsSectionLabel
import me.dwidar.shaterai.feature.meetings.presentation.ui.preview.previewMeetings
import me.dwidar.shaterai.feature.ui_kit_feature.components.ShaterExtendedFab
import me.dwidar.shaterai.feature.ui_kit_feature.components.ShaterTopAppBar
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterAITheme

/**
 * Stateless meetings list screen. The [topBar] is supplied by the caller so previews don't need
 * Hilt; the app passes a [ShaterTopAppBar] hosting the shared app settings actions.
 */
@Composable
fun MeetingsContent(
    state: MeetingsState,
    onIntent: (MeetingsIntent) -> Unit,
    topBar: @Composable () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground,
        topBar = topBar,
        floatingActionButton = {
            ShaterExtendedFab(
                text = stringResource(R.string.meetings_new_meeting),
                iconResId = R.drawable.ic_add,
                onClick = { onIntent(MeetingsIntent.OnNewMeetingClicked) },
                contentDescription = stringResource(R.string.meetings_new_meeting_cd),
                // Scaffold already adds 16dp around the FAB; the design wants 20dp / 24dp.
                modifier = Modifier.padding(end = 4.dp, bottom = 8.dp),
            )
        },
    ) { innerPadding ->
        Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            when {
                state.isLoading -> MeetingsLoadingShimmer()
                state.meetings.isEmpty() -> MeetingsEmptyState()
                else -> {
                    MeetingsSectionLabel(count = state.meetings.size)
                    MeetingsList(
                        meetings = state.meetings,
                        onMeetingClick = { onIntent(MeetingsIntent.OnMeetingClicked(it)) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun PreviewTopBar(isDarkTheme: Boolean) {
    ShaterTopAppBar {
        AppSettingsActionsContent(
            state = AppSettingsState(selectedLanguage = AppLanguageEntity.ENGLISH),
            isDarkTheme = isDarkTheme,
            onIntent = {},
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun MeetingsContentLightPreview() {
    ShaterAITheme(darkTheme = false) {
        MeetingsContent(
            state = MeetingsState(isLoading = false, meetings = previewMeetings()),
            onIntent = {},
            topBar = { PreviewTopBar(isDarkTheme = false) },
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun MeetingsContentDarkPreview() {
    ShaterAITheme(darkTheme = true) {
        MeetingsContent(
            state = MeetingsState(isLoading = false, meetings = previewMeetings()),
            onIntent = {},
            topBar = { PreviewTopBar(isDarkTheme = true) },
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844, locale = "ar")
@Composable
private fun MeetingsContentArabicPreview() {
    ShaterAITheme(darkTheme = false) {
        MeetingsContent(
            state = MeetingsState(isLoading = false, meetings = previewMeetings()),
            onIntent = {},
            topBar = { PreviewTopBar(isDarkTheme = false) },
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun MeetingsContentLoadingPreview() {
    ShaterAITheme(darkTheme = false) {
        MeetingsContent(
            state = MeetingsState(isLoading = true),
            onIntent = {},
            topBar = { PreviewTopBar(isDarkTheme = false) },
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun MeetingsContentEmptyPreview() {
    ShaterAITheme(darkTheme = false) {
        MeetingsContent(
            state = MeetingsState(isLoading = false, meetings = emptyList()),
            onIntent = {},
            topBar = { PreviewTopBar(isDarkTheme = false) },
        )
    }
}
