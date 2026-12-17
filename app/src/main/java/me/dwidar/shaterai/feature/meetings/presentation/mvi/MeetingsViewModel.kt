package me.dwidar.shaterai.feature.meetings.presentation.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import me.dwidar.shaterai.feature.meetings.domain.usecase.ObserveMeetingsUseCase
import javax.inject.Inject

@HiltViewModel
class MeetingsViewModel @Inject constructor(
    private val observeMeetings: ObserveMeetingsUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(MeetingsState())
    val uiState: StateFlow<MeetingsState> = _uiState.asStateFlow()

    private val _effects = Channel<MeetingsEffect>(Channel.BUFFERED)
    val effects: Flow<MeetingsEffect> = _effects.receiveAsFlow()

    init {
        viewModelScope.launch {
            observeMeetings().collect { meetings ->
                _uiState.update { it.copy(isLoading = false, meetings = meetings) }
            }
        }
    }

    fun onIntent(intent: MeetingsIntent) {
        when (intent) {
            is MeetingsIntent.OnMeetingClicked ->
                sendEffect(MeetingsEffect.NavigateToMeetingDetails(intent.meetingId))

            MeetingsIntent.OnNewMeetingClicked -> sendEffect(MeetingsEffect.NavigateToNewRecording)
        }
    }

    private fun sendEffect(effect: MeetingsEffect) {
        viewModelScope.launch { _effects.send(effect) }
    }
}
