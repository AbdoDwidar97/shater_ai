# MVI + Clean Architecture Template (Jetpack Compose)

This reference contains production-ready Kotlin templates for building features with **Clean Architecture + DDD + MVI** in ShaterAI.

---

## 1. Domain Layer (Pure Kotlin)

### Domain Entity: `MeetingEntity.kt` (`domain/entity/`)
```kotlin
package me.dwidar.shaterai.feature.meetings.domain.entity

import kotlin.time.Duration

// Domain classes always end in `Entity`. Display text is derived in the UI layer by a helper object.
data class MeetingEntity(
    val id: String,
    val title: String,
    val summary: String,
    val recordedAtEpochMillis: Long,
    val duration: Duration
)
```

### Data Model + Mapper: `MeetingDataModel.kt` (`data/model/`)
```kotlin
package me.dwidar.shaterai.feature.meetings.data.model

import me.dwidar.shaterai.feature.meetings.domain.entity.MeetingEntity
import kotlin.time.Duration.Companion.minutes

// Data classes always end in `DataModel`. The mapper lives in THIS file; no separate mapper file/folder.
data class MeetingDataModel(
    val id: String,
    val title: String,
    val summary: String,
    val recordedAtEpochMillis: Long,
    val durationMinutes: Long
)

fun MeetingDataModel.toEntity(): MeetingEntity = MeetingEntity(
    id = id,
    title = title,
    summary = summary,
    recordedAtEpochMillis = recordedAtEpochMillis,
    duration = durationMinutes.minutes
)
```

### Repository Interface: `MeetingsRepository.kt`
```kotlin
package me.dwidar.shaterai.feature.meetings.domain.repository

import kotlinx.coroutines.flow.Flow
import me.dwidar.shaterai.feature.meetings.domain.entity.MeetingEntity
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterElevation

interface MeetingsRepository {
    fun getRecentMeetings(): Flow<List<MeetingEntity>>
    suspend fun searchMeetings(query: String): List<MeetingEntity>
}
```

### Domain Use Case: `GetRecentMeetingsUseCase.kt`
```kotlin
package me.dwidar.shaterai.feature.meetings.domain.usecase

import kotlinx.coroutines.flow.Flow
import me.dwidar.shaterai.feature.meetings.domain.entity.MeetingEntity
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterElevation
import me.dwidar.shaterai.feature.meetings.domain.repository.MeetingsRepository

class GetRecentMeetingsUseCase(
    private val repository: MeetingsRepository
) {
    operator fun invoke(): Flow<List<MeetingEntity>> = repository.getRecentMeetings()
}
```

---

## 2. Presentation Layer: MVI Contract

### File: `MeetingsContract.kt`
```kotlin
package me.dwidar.shaterai.feature.meetings.presentation.mvi

import androidx.compose.runtime.Immutable
import me.dwidar.shaterai.feature.meetings.domain.entity.MeetingEntity
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterElevation

// 1. Single Immutable UI State
@Immutable
data class MeetingsState(
    val isLoading: Boolean = false,
    val searchQuery: String = "",
    val meetings: List<MeetingEntity> = emptyList(),
    val errorMessage: String? = null
)

// 2. User Intents / Events
sealed interface MeetingsIntent {
    data class OnSearchQueryChanged(val query: String) : MeetingsIntent
    data class OnMeetingClicked(val meetingId: String) : MeetingsIntent
    data object OnRecordFabClicked : MeetingsIntent
    data object OnFilterClicked : MeetingsIntent
    data object OnViewAllClicked : MeetingsIntent
    data object OnThemeToggleClicked : MeetingsIntent
}

// 3. One-off Side Effects
sealed interface MeetingsEffect {
    data class NavigateToMeetingDetails(val meetingId: String) : MeetingsEffect
    data object NavigateToNewRecording : MeetingsEffect
    data class ShowMessage(val message: String) : MeetingsEffect
}
```

---

## 3. Presentation Layer: ViewModel

### File: `MeetingsViewModel.kt`
```kotlin
package me.dwidar.shaterai.feature.meetings.presentation.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import me.dwidar.shaterai.feature.meetings.domain.usecase.GetRecentMeetingsUseCase

class MeetingsViewModel(
    private val getRecentMeetingsUseCase: GetRecentMeetingsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(MeetingsState())
    val uiState: StateFlow<MeetingsState> = _uiState.asStateFlow()

    private val _effectChannel = Channel<MeetingsEffect>(Channel.BUFFERED)
    val effectFlow = _effectChannel.receiveAsFlow()

    init {
        loadRecentMeetings()
    }

    fun onIntent(intent: MeetingsIntent) {
        when (intent) {
            is MeetingsIntent.OnSearchQueryChanged -> {
                _uiState.update { it.copy(searchQuery = intent.query) }
            }
            is MeetingsIntent.OnMeetingClicked -> {
                sendEffect(MeetingsEffect.NavigateToMeetingDetails(intent.meetingId))
            }
            is MeetingsIntent.OnRecordFabClicked -> {
                sendEffect(MeetingsEffect.NavigateToNewRecording)
            }
            is MeetingsIntent.OnFilterClicked -> {
                sendEffect(MeetingsEffect.ShowMessage("Filter clicked"))
            }
            is MeetingsIntent.OnViewAllClicked -> {
                sendEffect(MeetingsEffect.ShowMessage("View all clicked"))
            }
            is MeetingsIntent.OnThemeToggleClicked -> {
                // Toggle theme logic
            }
        }
    }

    private fun loadRecentMeetings() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            getRecentMeetingsUseCase().collect { meetings ->
                _uiState.update { it.copy(isLoading = false, meetings = meetings) }
            }
        }
    }

    private fun sendEffect(effect: MeetingsEffect) {
        viewModelScope.launch {
            _effectChannel.send(effect)
        }
    }
}
```

---

## 4. Presentation Layer: Screen Composable

### File: `MeetingsScreen.kt`
```kotlin
package me.dwidar.shaterai.feature.meetings.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import me.dwidar.shaterai.feature.meetings.presentation.mvi.MeetingsEffect
import me.dwidar.shaterai.feature.meetings.presentation.mvi.MeetingsIntent
import me.dwidar.shaterai.feature.meetings.presentation.mvi.MeetingsState
import me.dwidar.shaterai.feature.meetings.presentation.mvi.MeetingsViewModel

@Composable
fun MeetingsScreen(
    viewModel: MeetingsViewModel,
    onNavigateToDetails: (String) -> Unit,
    onNavigateToRecording: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.effectFlow.collect { effect ->
            when (effect) {
                is MeetingsEffect.NavigateToMeetingDetails -> onNavigateToDetails(effect.meetingId)
                is MeetingsEffect.NavigateToNewRecording -> onNavigateToRecording()
                is MeetingsEffect.ShowMessage -> { /* Show snackbar */ }
            }
        }
    }

    MeetingsContent(
        state = state,
        onIntent = viewModel::onIntent,
        modifier = modifier
    )
}

@Composable
fun MeetingsContent(
    state: MeetingsState,
    onIntent: (MeetingsIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) { innerPadding ->
        // Render screen sections (Header, Search, MeetingCards list, BottomNav)
    }
}
```

### UI Helper Object: `MeetingMetaFormatter.kt` (`presentation/ui/helper/`)
```kotlin
package me.dwidar.shaterai.feature.meetings.presentation.ui.helper

import android.content.res.Resources
import me.dwidar.shaterai.R
import kotlin.time.Duration

// Singleton, stateless, one public method per job. Resources is a parameter, not a field.
object MeetingMetaFormatter {

    fun formatMeta(resources: Resources, recordedAtEpochMillis: Long, duration: Duration): String =
        resources.getString(
            R.string.meeting_meta,
            formatDate(resources, recordedAtEpochMillis),
            formatDuration(resources, duration),
        )

    fun formatDate(resources: Resources, recordedAtEpochMillis: Long): String = TODO("Today / Yesterday / Dec 8")

    fun formatDuration(resources: Resources, duration: Duration): String = TODO("42 min / 1 h 15 min")
}
```
Call it directly from the UI: `MeetingMetaFormatter.formatMeta(LocalContext.current.resources, ...)`.

### Local Persistence: `LocalDataSourceManager`
```kotlin
@Singleton
class AppSettingsLocalDataSource @Inject constructor(
    private val localDataSourceManager: LocalDataSourceManager,
) {
    fun getThemeModeName(): String? = localDataSourceManager.getValue<String>(KEY_THEME_MODE)
    fun setThemeModeName(name: String) = localDataSourceManager.setValue(KEY_THEME_MODE, name)

    private companion object { const val KEY_THEME_MODE = "theme_mode" }
}
```

---

## 5. UI Kit Feature & Component Isolation (`ui_kit_feature`)

Reusable components across screens live in `feature/ui_kit_feature/components/`. **Each component must have its own dedicated file and preview.**

### Example Shared Component: `ShaterSearchBar.kt`
*Location: `me.dwidar.shaterai.feature.ui_kit_feature.components.ShaterSearchBar.kt`*
```kotlin
package me.dwidar.shaterai.feature.ui_kit_feature.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterAITheme

@Composable
fun ShaterSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    placeholder: String = "Search meeting summaries...",
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .background(MaterialTheme.colorScheme.surface, CircleShape)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icon and TextField
        Text(
            text = if (query.isEmpty()) placeholder else query,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ShaterSearchBarPreview() {
    ShaterAITheme {
        ShaterSearchBar(
            query = "",
            onQueryChange = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}
```

### Example Feature Component: `MeetingCard.kt`
*Location: `me.dwidar.shaterai.feature.meetings.presentation.ui.components.MeetingCard.kt`*
```kotlin
package me.dwidar.shaterai.feature.meetings.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.time.Duration.Companion.minutes
import me.dwidar.shaterai.feature.meetings.domain.entity.MeetingEntity
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterElevation
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterAITheme

@Composable
fun MeetingCard(
    meeting: MeetingEntity,
    metaText: String, // built by MeetingMetaFormatter.formatMeta(resources, ...) in the parent list
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(ShaterElevation.CardBorder, MaterialTheme.colorScheme.outline),
        elevation = CardDefaults.cardElevation(defaultElevation = ShaterElevation.Card)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = meeting.title)
            Text(text = metaText)
            Text(text = meeting.summary)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MeetingCardPreview() {
    ShaterAITheme {
        MeetingCard(
            meeting = MeetingEntity(
                id = "1",
                title = "Q3 Product Roadmap",
                summary = "Decided to align Q3 delivery dates with marketing milestone.",
                recordedAtEpochMillis = 0L,
                duration = 45.minutes
            ),
            metaText = "Today · 45 min",
            onClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}
```
