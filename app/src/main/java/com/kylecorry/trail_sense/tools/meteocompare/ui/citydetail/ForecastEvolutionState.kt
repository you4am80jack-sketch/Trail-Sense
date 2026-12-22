package com.kylecorry.trail_sense.tools.meteocompare.ui.citydetail

import com.kylecorry.trail_sense.tools.meteocompare.domain.model.ForecastEvolutionHighlight
import com.kylecorry.trail_sense.tools.meteocompare.domain.model.ForecastEvolutionReport

sealed interface ForecastEvolutionState {
    data object Idle : ForecastEvolutionState
    data object Loading : ForecastEvolutionState
    data class Loaded(
        val report: ForecastEvolutionReport,
        val highlight: ForecastEvolutionHighlight?
    ) : ForecastEvolutionState
    data class BuildingHistory(val oldestSnapshotAt: java.time.Instant?) : ForecastEvolutionState
    data object Unavailable : ForecastEvolutionState
    data class Error(val message: String?) : ForecastEvolutionState
}
