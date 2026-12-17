package me.dwidar.shaterai.feature.meetings

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import me.dwidar.shaterai.feature.meetings.domain.usecase.ObserveMeetingsUseCase
import me.dwidar.shaterai.feature.meetings.presentation.mvi.MeetingsEffect
import me.dwidar.shaterai.feature.meetings.presentation.mvi.MeetingsIntent
import me.dwidar.shaterai.feature.meetings.presentation.mvi.MeetingsViewModel
import me.dwidar.shaterai.testutil.MainDispatcherRule
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class MeetingsViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakeMeetingsRepository()
    private fun viewModel() = MeetingsViewModel(ObserveMeetingsUseCase(repository))

    @Test
    fun `starts in the loading state`() {
        val state = viewModel().uiState.value

        assertTrue(state.isLoading)
        assertTrue(state.meetings.isEmpty())
    }

    @Test
    fun `loading ends with the meetings once they arrive`() {
        val viewModel = viewModel()

        repository.emit(listOf(meeting("1", 100), meeting("2", 200)))

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertEquals(listOf("2", "1"), state.meetings.map { it.id })
    }

    @Test
    fun `an empty list ends loading with no meetings`() {
        val viewModel = viewModel()

        repository.emit(emptyList())

        assertFalse(viewModel.uiState.value.isLoading)
        assertTrue(viewModel.uiState.value.meetings.isEmpty())
    }

    @Test
    fun `clicking a meeting navigates to its details`() = runTest {
        val viewModel = viewModel()

        viewModel.onIntent(MeetingsIntent.OnMeetingClicked("42"))

        assertEquals(MeetingsEffect.NavigateToMeetingDetails("42"), viewModel.effects.first())
    }

    @Test
    fun `clicking new meeting navigates to recording`() = runTest {
        val viewModel = viewModel()

        viewModel.onIntent(MeetingsIntent.OnNewMeetingClicked)

        assertEquals(MeetingsEffect.NavigateToNewRecording, viewModel.effects.first())
    }
}
