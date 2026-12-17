package me.dwidar.shaterai.feature.meetings.domain.repository

import kotlinx.coroutines.flow.Flow
import me.dwidar.shaterai.feature.meetings.domain.model.Meeting

interface MeetingsRepository {
    fun observeMeetings(): Flow<List<Meeting>>
}
