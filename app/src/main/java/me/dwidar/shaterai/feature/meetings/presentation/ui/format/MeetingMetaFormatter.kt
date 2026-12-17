package me.dwidar.shaterai.feature.meetings.presentation.ui.format

import android.content.res.Resources
import android.icu.text.DateFormat
import android.icu.util.ULocale
import me.dwidar.shaterai.R
import java.util.Calendar
import java.util.Date
import kotlin.time.Duration

/**
 * Builds the card metadata line, e.g. "Today · 42 min", "Yesterday · 1 h 15 min" or
 * "Dec 8 · 55 min". It follows the app language through [resources]; digits stay Latin as in
 * the design, including in Arabic ("8 ديسمبر · 42 دقيقة").
 */
class MeetingMetaFormatter(private val resources: Resources) {

    fun format(
        recordedAtEpochMillis: Long,
        duration: Duration,
        nowEpochMillis: Long = System.currentTimeMillis(),
    ): String = resources.getString(
        R.string.meeting_meta,
        formatDate(recordedAtEpochMillis, nowEpochMillis),
        formatDuration(duration),
    )

    private fun formatDate(recordedAtEpochMillis: Long, nowEpochMillis: Long): String =
        when (daysBetween(recordedAtEpochMillis, nowEpochMillis)) {
            0L -> resources.getString(R.string.meeting_date_today)
            1L -> resources.getString(R.string.meeting_date_yesterday)
            else -> {
                val locale = resources.configuration.locales[0]
                val uLocale = ULocale.forLanguageTag(locale.toLanguageTag() + "-u-nu-latn")
                DateFormat.getInstanceForSkeleton("MMMd", uLocale).format(Date(recordedAtEpochMillis))
            }
        }

    private fun formatDuration(duration: Duration): String {
        val totalMinutes = duration.inWholeMinutes.toInt()
        val hours = totalMinutes / 60
        val minutes = totalMinutes % 60
        val minutesText = resources.getString(R.string.meeting_duration_minutes, minutes)
        if (hours == 0) return minutesText
        val hoursText = resources.getQuantityString(R.plurals.meeting_duration_hours, hours, hours)
        return if (minutes == 0) {
            hoursText
        } else {
            resources.getString(R.string.meeting_duration_hours_and_minutes, hoursText, minutesText)
        }
    }

    private fun daysBetween(fromEpochMillis: Long, toEpochMillis: Long): Long {
        val dayMillis = 24L * 60 * 60 * 1000
        return Math.round((startOfDay(toEpochMillis) - startOfDay(fromEpochMillis)).toDouble() / dayMillis)
    }

    private fun startOfDay(epochMillis: Long): Long = Calendar.getInstance().apply {
        timeInMillis = epochMillis
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }.timeInMillis
}
