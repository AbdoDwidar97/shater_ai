package me.dwidar.shaterai.feature.meetings.domain.usecase

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import me.dwidar.shaterai.feature.meetings.domain.entity.MeetingEntity
import me.dwidar.shaterai.feature.meetings.domain.repository.MeetingsRepository
import javax.inject.Inject

/** Streams all meetings, newest first. */
class ObserveMeetingsUseCase @Inject constructor(
    private val repository: MeetingsRepository,
) {
    operator fun invoke(): Flow<List<MeetingEntity>> =
        repository.observeMeetings().map { meetings -> meetings.sortedByDescending { it.recordedAtEpochMillis } }
}
