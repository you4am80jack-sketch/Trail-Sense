package com.kylecorry.trail_sense.tools.meteocompare.domain.repository

import com.kylecorry.trail_sense.tools.meteocompare.core.network.ApiResult
import com.kylecorry.trail_sense.tools.meteocompare.domain.model.City
import com.kylecorry.trail_sense.tools.meteocompare.domain.model.ForecastEvolutionSample
import com.kylecorry.trail_sense.tools.meteocompare.domain.model.WeatherModel
import java.time.Instant
import java.time.LocalDate

/** Historique local des prévisions enregistrées lors des refreshs frais de MeteoCompare. */
data class ForecastEvolutionHistoryData(
    val samples: List<ForecastEvolutionSample>,
    val oldestSnapshotAt: Instant?
)

interface ForecastEvolutionRepository {
    suspend fun getPreviousForecasts(
        city: City,
        models: List<WeatherModel>,
        startDate: LocalDate,
        endDate: LocalDate,
        referenceAt: Instant
    ): ApiResult<ForecastEvolutionHistoryData>
}
