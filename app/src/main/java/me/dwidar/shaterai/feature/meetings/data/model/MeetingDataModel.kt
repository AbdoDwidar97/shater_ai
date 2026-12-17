package me.dwidar.shaterai.feature.meetings.data.model

import me.dwidar.shaterai.feature.meetings.domain.entity.MeetingEntity
import kotlin.time.Duration.Companion.minutes

/** Stored form of a meeting. [durationMinutes] keeps the stored value a plain number. */
data class MeetingDataModel(
    val id: String,
    val title: String,
    val summary: String,
    val recordedAtEpochMillis: Long,
    val durationMinutes: Long,
)

fun MeetingDataModel.toEntity(): MeetingEntity = MeetingEntity(
    id = id,
    title = title,
    summary = summary,
    recordedAtEpochMillis = recordedAtEpochMillis,
    duration = durationMinutes.minutes,
)
