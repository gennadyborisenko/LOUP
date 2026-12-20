package com.example.theloup.domain.usecase

import com.example.theloup.domain.model.TrainingLoad
import com.example.theloup.domain.model.TrainingRecommendation
import com.example.theloup.domain.model.Wellbeing
import javax.inject.Inject
import kotlin.math.roundToInt

/**
 * Простая эвристика готовности к тренировке.
 * score 0..100, где 80+ — можно выкладываться, <40 — восстановление/отдых.
 */
class TrainingRecommendationUseCase @Inject constructor() {

    operator fun invoke(wellbeing: Wellbeing): TrainingRecommendation {
        if (wellbeing.hasCold) {
            return TrainingRecommendation(
                score = 20,
                load = TrainingLoad.REST,
                title = "Лучше отдохнуть",
                advice = "Есть признаки простуды. Отложи интенсивные тренировки до выздоровления."
            )
        }
        if (wellbeing.hasInjury) {
            return TrainingRecommendation(
                score = 30,
                load = TrainingLoad.LOW,
                title = "Береги травму",
                advice = "Не нагружай повреждённую зону. При необходимости обратись к врачу."
            )
        }

        var score = 55.0
        score += (wellbeing.sleepHours.coerceIn(0f, 10f) - 7f) * 6.0
        score += (wellbeing.sleepQuality.coerceIn(1, 5) - 3) * 6.0
        score += (wellbeing.energyLevel.coerceIn(1, 5) - 3) * 8.0
        score -= (wellbeing.stressLevel.coerceIn(1, 5) - 2) * 6.0
        score -= (wellbeing.muscleSoreness.coerceIn(1, 5) - 2) * 7.0

        val finalScore = score.roundToInt().coerceIn(0, 100)
        return when {
            finalScore >= 80 -> TrainingRecommendation(
                score = finalScore,
                load = TrainingLoad.HIGH,
                title = "Можно выкладываться",
                advice = "Отличный день для интенсивной тренировки или попытки на результат."
            )
            finalScore >= 60 -> TrainingRecommendation(
                score = finalScore,
                load = TrainingLoad.MEDIUM,
                title = "Рабочий день",
                advice = "Хороший тонус: подойдёт лёгкий темп, интервалы или силовая работа."
            )
            finalScore >= 40 -> TrainingRecommendation(
                score = finalScore,
                load = TrainingLoad.LOW,
                title = "Восстановление",
                advice = "Снизь нагрузку: восстановительная пробежка или спокойная активность."
            )
            else -> TrainingRecommendation(
                score = finalScore,
                load = TrainingLoad.REST,
                title = "Отдых",
                advice = "Организму нужен отдых. Сон, вода и лёгкая растяжка помогут восстановиться."
            )
        }
    }
}
