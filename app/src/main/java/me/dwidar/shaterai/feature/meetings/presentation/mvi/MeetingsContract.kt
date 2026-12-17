package me.dwidar.shaterai.feature.meetings.presentation.mvi

import androidx.compose.runtime.Immutable
import me.dwidar.shaterai.feature.meetings.domain.entity.MeetingEntity

@Immutable
data class MeetingsState(
    val isLoading: Boolean = true,
    val meetings: List<MeetingEntity> = emptyList(),
)

sealed interface MeetingsIntent {
    data class OnMeetingClicked(val meetingId: String) : MeetingsIntent
    data object OnNewMeetingClicked : MeetingsIntent
}

sealed interface MeetingsEffect {
    data class NavigateToMeetingDetails(val meetingId: String) : MeetingsEffect
    data object NavigateToNewRecording : MeetingsEffect
}
