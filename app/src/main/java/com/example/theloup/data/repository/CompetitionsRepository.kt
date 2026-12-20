package com.example.theloup.data.repository

import com.example.theloup.domain.model.RunningEvent
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import org.jsoup.Jsoup
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Репозиторий соревнований: парсинг russiarunning.com через Jsoup.
 */
@Singleton
class CompetitionsRepository @Inject constructor() {

    suspend fun fetchUpcomingEvents(limit: Int = 20): List<RunningEvent> {
        return withContext(Dispatchers.IO) {
            try {
                ensureActive()
                val document = Jsoup.connect(URL)
                    .userAgent(USER_AGENT)
                    .timeout(TIMEOUT_MS)
                    .followRedirects(true)
                    .get()
                ensureActive()

                document.select("article.event-card").take(limit).mapNotNull { card ->
                    val title = card.selectFirst("a.event-card__name")?.text()?.trim().orEmpty()
                    if (title.isEmpty()) return@mapNotNull null
                    RunningEvent(
                        id = card.attr("data-id").ifEmpty { title.hashCode().toString() },
                        title = title,
                        date = card.selectFirst("p.color-primary")?.text()?.trim().orEmpty(),
                        location = card
                            .selectFirst("span.event-card__location-text")
                            ?.text()?.trim().orEmpty(),
                        distance = card
                            .selectFirst("span.multiselect__single span")
                            ?.text()?.trim().orEmpty(),
                        price = card.selectFirst("div.event-card__cost")?.ownText()?.trim().orEmpty(),
                        url = card.selectFirst("a.event-card__name")?.attr("abs:href").orEmpty(),
                        imageUrl = card.selectFirst("img.event-card__img")?.attr("abs:src"),
                        registrationDeadline = null
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                emptyList()
            }
        }
    }

    companion object {
        private const val URL = "https://reg.russiarunning.com/events/future"
        private const val USER_AGENT =
            "Mozilla/5.0 (Linux; Android 14; Pixel 7) AppleWebKit/537.36 " +
                "(KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36"
        private const val TIMEOUT_MS = 15_000
    }
}

