package me.dwidar.shaterai.feature.meetings.data.datasource

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flow
import me.dwidar.shaterai.feature.meetings.data.model.MeetingDataModel
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

/**
 * In-memory mock source. Titles and summaries are meeting content, so the list is a fixed mix of
 * English and Arabic that does not depend on the app language. The first emission is delayed
 * about a second to simulate loading; later collectors get the cached list immediately.
 */
@Singleton
class MeetingsLocalDataSource @Inject constructor() {

    private val meetings = MutableStateFlow<List<MeetingDataModel>?>(null)

    fun observeMeetings(): Flow<List<MeetingDataModel>> = flow {
        if (meetings.value == null) {
            delay(SIMULATED_LATENCY_MILLIS)
            meetings.value = seed()
        }
        emitAll(meetings.filterNotNull())
    }

    private fun seed(): List<MeetingDataModel> {
        val now = System.currentTimeMillis()
        fun daysAgo(days: Long) = now - TimeUnit.DAYS.toMillis(days)
        return listOf(
            MeetingDataModel(
                id = "1",
                title = "Product Roadmap Sync",
                summary = "Q1 priorities agreed, launch moved to March 4 and owners assigned for pricing and beta.",
                recordedAtEpochMillis = now,
                durationMinutes = 42,
            ),
            MeetingDataModel(
                id = "2",
                title = "مقدمة في تعلّم الآلة",
                summary = "المحاضرة 4: الانحدار التدريجي ودوال الخسارة وتأثير معدل التعلّم على التدريب.",
                recordedAtEpochMillis = daysAgo(1),
                durationMinutes = 75,
            ),
            MeetingDataModel(
                id = "3",
                title = "Client Kickoff: Nile Logistics",
                summary = "Scope, timeline and budget confirmed. Design team to share first concepts next week.",
                recordedAtEpochMillis = daysAgo(8),
                durationMinutes = 55,
            ),
            MeetingDataModel(
                id = "4",
                title = "الكيمياء العضوية، المحاضرة 9",
                summary = "آليات التفاعل في الاستبدال النيوكليوفيلي مع أمثلة على SN1 مقابل SN2.",
                recordedAtEpochMillis = daysAgo(9),
                durationMinutes = 80,
            ),
            MeetingDataModel(
                id = "5",
                title = "Hiring Panel Debrief",
                summary = "Feedback on three finalists for the senior engineer role and next-step decisions.",
                recordedAtEpochMillis = daysAgo(11),
                durationMinutes = 30,
            ),
            MeetingDataModel(
                id = "6",
                title = "تخطيط الميزانية 2027",
                summary = "مراجعة ميزانيات الكوادر والأدوات والسفر مع أسئلة مفتوحة للفريق المالي.",
                recordedAtEpochMillis = daysAgo(13),
                durationMinutes = 48,
            ),
        )
    }

    private companion object {
        const val SIMULATED_LATENCY_MILLIS = 1_000L
    }
}
