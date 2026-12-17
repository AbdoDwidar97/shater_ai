package me.dwidar.shaterai.feature.meetings

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import me.dwidar.shaterai.feature.meetings.domain.usecase.ObserveMeetingsUseCase
import org.junit.Assert.assertEquals
import org.junit.Test

class ObserveMeetingsUseCaseTest {

    @Test
    fun `meetings are sorted newest first`() = runTest {
        val repository = FakeMeetingsRepository()
        repository.emit(listOf(meeting("old", 100), meeting("new", 300), meeting("mid", 200)))

        val result = ObserveMeetingsUseCase(repository)().first()

        assertEquals(listOf("new", "mid", "old"), result.map { it.id })
    }
}
