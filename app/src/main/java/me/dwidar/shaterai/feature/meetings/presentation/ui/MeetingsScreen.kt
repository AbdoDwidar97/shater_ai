package me.dwidar.shaterai.feature.meetings.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import me.dwidar.shaterai.feature.app_settings.presentation.ui.AppSettingsActions
import me.dwidar.shaterai.feature.meetings.presentation.mvi.MeetingsEffect
import me.dwidar.shaterai.feature.meetings.presentation.mvi.MeetingsViewModel
import me.dwidar.shaterai.feature.ui_kit_feature.components.ShaterTopAppBar

/** Stateful route of the meetings list: wires the ViewModel, navigation effects and top bar. */
@Composable
fun MeetingsScreen(
    onNavigateToDetails: (meetingId: String) -> Unit,
    onNavigateToRecording: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MeetingsViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val currentOnNavigateToDetails by rememberUpdatedState(onNavigateToDetails)
    val currentOnNavigateToRecording by rememberUpdatedState(onNavigateToRecording)

    LaunchedEffect(viewModel) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is MeetingsEffect.NavigateToMeetingDetails -> currentOnNavigateToDetails(effect.meetingId)
                MeetingsEffect.NavigateToNewRecording -> currentOnNavigateToRecording()
            }
        }
    }

    MeetingsContent(
        state = state,
        onIntent = viewModel::onIntent,
        topBar = { ShaterTopAppBar { AppSettingsActions() } },
        modifier = modifier,
    )
}
