package com.example.theloup.domain.usecase

import com.example.theloup.data.repository.CompetitionsRepository
import com.example.theloup.domain.model.RunningEvent
import javax.inject.Inject

/**
 * UseCase: загрузка предстоящих соревнований с russiarunning.com.
 */
class GetCompetitionsUseCase @Inject constructor(
    private val repository: CompetitionsRepository
) {
    suspend operator fun invoke(limit: Int = 20): Result<List<RunningEvent>> {
        return try {
            val events = repository.fetchUpcomingEvents(limit)
            if (events.isEmpty()) {
                Result.failure(Exception("Не удалось загрузить соревнования. Проверьте интернет."))
            } else {
                Result.success(events)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
