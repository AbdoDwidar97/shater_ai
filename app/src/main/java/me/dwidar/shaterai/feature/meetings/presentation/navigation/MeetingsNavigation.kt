package me.dwidar.shaterai.feature.meetings.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import me.dwidar.shaterai.feature.meetings.presentation.ui.MeetingsScreen

/** Type-safe route of the meetings list (the app's start destination). */
@Serializable
data object MeetingsRoute

fun NavGraphBuilder.meetingsScreen(
    onNavigateToDetails: (meetingId: String) -> Unit,
    onNavigateToRecording: () -> Unit,
) {
    composable<MeetingsRoute> {
        MeetingsScreen(
            onNavigateToDetails = onNavigateToDetails,
            onNavigateToRecording = onNavigateToRecording,
        )
    }
}
