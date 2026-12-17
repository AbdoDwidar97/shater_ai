package me.dwidar.shaterai.feature.meetings.presentation.ui.preview

import me.dwidar.shaterai.feature.meetings.domain.entity.MeetingEntity
import kotlin.time.Duration.Companion.minutes

private const val DAY_MILLIS = 24L * 60 * 60 * 1000

/** Sample meetings used only by @Preview functions. */
internal fun previewMeetings(now: Long = System.currentTimeMillis()): List<MeetingEntity> = listOf(
    MeetingEntity(
        id = "1",
        title = "Product Roadmap Sync",
        summary = "Q1 priorities agreed, launch moved to March 4 and owners assigned for pricing and beta.",
        recordedAtEpochMillis = now,
        duration = 42.minutes,
    ),
    MeetingEntity(
        id = "2",
        title = "مقدمة في تعلّم الآلة",
        summary = "المحاضرة 4: الانحدار التدريجي ودوال الخسارة وتأثير معدل التعلّم على التدريب.",
        recordedAtEpochMillis = now - DAY_MILLIS,
        duration = 75.minutes,
    ),
    MeetingEntity(
        id = "3",
        title = "Client Kickoff: Nile Logistics",
        summary = "Scope, timeline and budget confirmed. Design team to share first concepts next week.",
        recordedAtEpochMillis = now - 8 * DAY_MILLIS,
        duration = 55.minutes,
    ),
    MeetingEntity(
        id = "4",
        title = "الكيمياء العضوية، المحاضرة 9",
        summary = "آليات التفاعل في الاستبدال النيوكليوفيلي مع أمثلة على SN1 مقابل SN2.",
        recordedAtEpochMillis = now - 9 * DAY_MILLIS,
        duration = 80.minutes,
    ),
)
