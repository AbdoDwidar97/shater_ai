package me.dwidar.shaterai.feature.meetings.domain.repository

import kotlinx.coroutines.flow.Flow
import me.dwidar.shaterai.feature.meetings.domain.entity.MeetingEntity

interface MeetingsRepository {
    fun observeMeetings(): Flow<List<MeetingEntity>>
}
