package me.dwidar.shaterai.feature.meetings.data.model

/** Stored form of a meeting. [durationMinutes] keeps the stored value a plain number. */
data class MeetingEntity(
    val id: String,
    val title: String,
    val summary: String,
    val recordedAtEpochMillis: Long,
    val durationMinutes: Long,
)
