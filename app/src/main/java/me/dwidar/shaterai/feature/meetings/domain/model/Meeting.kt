package me.dwidar.shaterai.feature.meetings.domain.model

import kotlin.time.Duration

/** A recorded meeting or lecture. Display text (dates, "42 min") is derived in the UI layer. */
data class Meeting(
    val id: String,
    val title: String,
    val summary: String,
    val recordedAtEpochMillis: Long,
    val duration: Duration,
)
