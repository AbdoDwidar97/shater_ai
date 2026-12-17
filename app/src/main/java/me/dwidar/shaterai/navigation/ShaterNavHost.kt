package me.dwidar.shaterai.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import me.dwidar.shaterai.feature.meetings.presentation.navigation.MeetingsRoute
import me.dwidar.shaterai.feature.meetings.presentation.navigation.meetingsScreen

/**
 * App-level navigation graph. Each feature owns its route and a `NavGraphBuilder` extension;
 * this host only wires them together.
 */
@Composable
fun ShaterNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navController,
        startDestination = MeetingsRoute,
        modifier = modifier,
    ) {
        meetingsScreen(
            onNavigateToDetails = { /* TODO: navigate once the meeting details screen exists */ },
            onNavigateToRecording = { /* TODO: navigate once the recording screen exists */ },
        )
    }
}
