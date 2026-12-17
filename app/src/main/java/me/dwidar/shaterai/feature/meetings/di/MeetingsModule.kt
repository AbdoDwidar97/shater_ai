package me.dwidar.shaterai.feature.meetings.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import me.dwidar.shaterai.feature.meetings.data.repository.MeetingsRepositoryImpl
import me.dwidar.shaterai.feature.meetings.domain.repository.MeetingsRepository

@Module
@InstallIn(SingletonComponent::class)
abstract class MeetingsModule {

    @Binds
    abstract fun bindMeetingsRepository(impl: MeetingsRepositoryImpl): MeetingsRepository
}
