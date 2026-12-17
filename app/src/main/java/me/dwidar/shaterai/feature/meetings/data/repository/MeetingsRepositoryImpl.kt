package me.dwidar.shaterai.feature.meetings.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import me.dwidar.shaterai.feature.meetings.data.datasource.MeetingsLocalDataSource
import me.dwidar.shaterai.feature.meetings.data.mapper.toDomain
import me.dwidar.shaterai.feature.meetings.domain.model.Meeting
import me.dwidar.shaterai.feature.meetings.domain.repository.MeetingsRepository
import javax.inject.Inject

class MeetingsRepositoryImpl @Inject constructor(
    private val localDataSource: MeetingsLocalDataSource,
) : MeetingsRepository {

    override fun observeMeetings(): Flow<List<Meeting>> =
        localDataSource.observeMeetings().map { entities -> entities.map { it.toDomain() } }
}
