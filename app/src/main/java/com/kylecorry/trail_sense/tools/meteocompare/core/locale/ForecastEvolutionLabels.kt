package com.kylecorry.trail_sense.tools.meteocompare.core.locale

import androidx.annotation.StringRes
import com.kylecorry.trail_sense.R
import com.kylecorry.trail_sense.tools.meteocompare.domain.model.ForecastEvolutionHighlight
import com.kylecorry.trail_sense.tools.meteocompare.domain.model.ForecastEvolutionTrend
import com.kylecorry.trail_sense.tools.meteocompare.domain.model.ForecastEvolutionVariable

/**
 * Ressource de libellé d'un signal d'évolution.
 *
 * Placée dans la couche de présentation partagée afin que l'UI Compose et les
 * notifications Android utilisent exactement le même vocabulaire sans créer
 * de dépendance `notification -> ui.citydetail`.
 */
@StringRes
internal fun evolutionHighlightTitleRes(highlight: ForecastEvolutionHighlight): Int = when {
    highlight.trend == ForecastEvolutionTrend.VOLATILE -> R.string.meteo_forecast_evolution_highlight_volatile
    highlight.variable == ForecastEvolutionVariable.TEMPERATURE &&
        highlight.trend == ForecastEvolutionTrend.INCREASING -> R.string.meteo_forecast_evolution_highlight_temp_up
    highlight.variable == ForecastEvolutionVariable.TEMPERATURE -> R.string.meteo_forecast_evolution_highlight_temp_down
    highlight.variable == ForecastEvolutionVariable.PRECIPITATION &&
        highlight.trend == ForecastEvolutionTrend.INCREASING -> R.string.meteo_forecast_evolution_highlight_precip_up
    highlight.variable == ForecastEvolutionVariable.PRECIPITATION -> R.string.meteo_forecast_evolution_highlight_precip_down
    highlight.variable == ForecastEvolutionVariable.WIND &&
        highlight.trend == ForecastEvolutionTrend.INCREASING -> R.string.meteo_forecast_evolution_highlight_wind_up
    else -> R.string.meteo_forecast_evolution_highlight_wind_down
}
