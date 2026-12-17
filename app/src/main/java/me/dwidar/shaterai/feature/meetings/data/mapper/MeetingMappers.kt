package me.dwidar.shaterai.feature.meetings.data.mapper

import me.dwidar.shaterai.feature.meetings.data.model.MeetingEntity
import me.dwidar.shaterai.feature.meetings.domain.model.Meeting
import kotlin.time.Duration.Companion.minutes

fun MeetingEntity.toDomain(): Meeting = Meeting(
    id = id,
    title = title,
    summary = summary,
    recordedAtEpochMillis = recordedAtEpochMillis,
    duration = durationMinutes.minutes,
)
