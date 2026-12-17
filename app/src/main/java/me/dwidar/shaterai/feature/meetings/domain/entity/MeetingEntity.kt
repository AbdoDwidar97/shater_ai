package me.dwidar.shaterai.feature.meetings.domain.entity

import kotlin.time.Duration

/** A recorded meeting or lecture. Display text (dates, "42 min") is derived in the UI layer. */
data class MeetingEntity(
    val id: String,
    val title: String,
    val summary: String,
    val recordedAtEpochMillis: Long,
    val duration: Duration,
)
