package me.dwidar.shaterai.feature.meetings.presentation.ui.helper

import android.content.res.Resources
import android.icu.text.DateFormat
import android.icu.util.ULocale
import me.dwidar.shaterai.R
import java.util.Calendar
import java.util.Date
import kotlin.time.Duration

/**
 * UI helpers for the meeting card metadata, e.g. "Today · 42 min", "Yesterday · 1 h 15 min" or
 * "Dec 8 · 55 min". Text follows the app language through the [Resources] passed in; digits stay
 * Latin as in the design, including in Arabic ("8 ديسمبر · 42 دقيقة"). Stateless, so a singleton.
 */
object MeetingMetaFormatter {

    private const val DAY_MILLIS = 24L * 60 * 60 * 1000

    /** The full metadata line: date and duration joined, e.g. "Today · 42 min". */
    fun formatMeta(
        resources: Resources,
        recordedAtEpochMillis: Long,
        duration: Duration,
        nowEpochMillis: Long = System.currentTimeMillis(),
    ): String = resources.getString(
        R.string.meeting_meta,
        formatDate(resources, recordedAtEpochMillis, nowEpochMillis),
        formatDuration(resources, duration),
    )

    /** "Today", "Yesterday", or a short month and day such as "Dec 8". */
    fun formatDate(
        resources: Resources,
        recordedAtEpochMillis: Long,
        nowEpochMillis: Long = System.currentTimeMillis(),
    ): String = when (daysBetween(recordedAtEpochMillis, nowEpochMillis)) {
        0L -> resources.getString(R.string.meeting_date_today)
        1L -> resources.getString(R.string.meeting_date_yesterday)
        else -> {
            val locale = resources.configuration.locales[0]
            val uLocale = ULocale.forLanguageTag(locale.toLanguageTag() + "-u-nu-latn")
            DateFormat.getInstanceForSkeleton("MMMd", uLocale).format(Date(recordedAtEpochMillis))
        }
    }

    /** "42 min", "1 h" or "1 h 15 min". */
    fun formatDuration(resources: Resources, duration: Duration): String {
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

    /** Whole calendar days from [fromEpochMillis] to [toEpochMillis]; 0 for the same day. */
    fun daysBetween(fromEpochMillis: Long, toEpochMillis: Long): Long =
        Math.round((startOfDay(toEpochMillis) - startOfDay(fromEpochMillis)).toDouble() / DAY_MILLIS)

    /** Midnight of the day containing [epochMillis], in the device time zone. */
    fun startOfDay(epochMillis: Long): Long = Calendar.getInstance().apply {
        timeInMillis = epochMillis
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }.timeInMillis
}
