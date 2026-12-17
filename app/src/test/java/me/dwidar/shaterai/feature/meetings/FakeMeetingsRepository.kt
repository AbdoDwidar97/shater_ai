package me.dwidar.shaterai.feature.meetings

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.filterNotNull
import me.dwidar.shaterai.feature.meetings.domain.entity.MeetingEntity
import me.dwidar.shaterai.feature.meetings.domain.repository.MeetingsRepository
import kotlin.time.Duration.Companion.minutes

/** Emits nothing until [emit] is called, so tests can observe the loading state. */
class FakeMeetingsRepository : MeetingsRepository {
    private val meetings = MutableStateFlow<List<MeetingEntity>?>(null)

    fun emit(list: List<MeetingEntity>) {
        meetings.value = list
    }

    override fun observeMeetings(): Flow<List<MeetingEntity>> = meetings.filterNotNull()
}

fun meeting(id: String, recordedAt: Long) = MeetingEntity(
    id = id,
    title = "Meeting $id",
    summary = "Summary $id",
    recordedAtEpochMillis = recordedAt,
    duration = 30.minutes,
)
