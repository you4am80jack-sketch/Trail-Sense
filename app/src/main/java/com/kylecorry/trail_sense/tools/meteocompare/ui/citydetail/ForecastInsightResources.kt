package com.kylecorry.trail_sense.tools.meteocompare.ui.citydetail

import androidx.annotation.StringRes
import com.kylecorry.trail_sense.R
import com.kylecorry.trail_sense.tools.meteocompare.domain.model.WeatherCondition

/** Ressources de titre partagées par l'application et ses widgets. */
@StringRes
internal fun likelyPrecipitationTitleRes(insight: ForecastInsight): Int =
    when (insight.targetCondition) {
        WeatherCondition.THUNDERSTORM -> R.string.meteo_forecast_insight_title_weather_thunderstorm
        WeatherCondition.FREEZING_RAIN -> R.string.meteo_forecast_insight_title_weather_freezing_rain
        WeatherCondition.SNOW,
        WeatherCondition.SNOW_SHOWERS -> R.string.meteo_forecast_insight_title_weather_snow
        else -> if (insight.isStrengtheningRainSignal) {
            R.string.meteo_forecast_insight_title_rain_strengthening
        } else {
            R.string.meteo_forecast_insight_title_rain_likely
        }
    }

@StringRes
internal fun disagreementTitleRes(reasons: Set<DivergenceReason>): Int =
    when (primaryDivergenceReason(reasons)) {
        DivergenceReason.PRECIPITATION -> R.string.meteo_forecast_insight_title_disagreement_rain
        DivergenceReason.WIND -> R.string.meteo_forecast_insight_title_disagreement_wind
        DivergenceReason.TEMPERATURE -> R.string.meteo_forecast_insight_title_disagreement_temperature
        DivergenceReason.CONDITION -> R.string.meteo_forecast_insight_title_disagreement_condition
        null -> R.string.meteo_forecast_insight_title_disagreement
    }

@StringRes
internal fun windEventTitleRes(insight: ForecastInsight): Int {
    val baseline = insight.value
    val target = insight.secondaryValue
    val delta = if (baseline != null && target != null) target - baseline else 0
    return when {
        (target ?: 0) >= 60 -> R.string.meteo_forecast_insight_title_wind_very_strong
        delta >= 15 -> R.string.meteo_forecast_insight_title_wind_rising
        else -> R.string.meteo_forecast_insight_title_wind_strong
    }
}

@StringRes
internal fun temperatureChangeTitleRes(insight: ForecastInsight): Int {
    val target = insight.targetValue
    val delta = insight.value ?: 0
    val uncertain = DivergenceReason.TEMPERATURE in insight.divergenceReasons
    return when {
        target != null && target <= 0 -> R.string.meteo_forecast_insight_title_temperature_frost
        insight.localHeatAnomalyC != null -> R.string.meteo_local_thermal_warm_insight
        uncertain -> R.string.meteo_forecast_insight_title_temperature_uncertain
        delta < 0 -> R.string.meteo_forecast_insight_title_temperature_unusual_cooling
        else -> R.string.meteo_forecast_insight_title_temperature_unusual_warming
    }
}

@StringRes
internal fun weatherChangeTitleRes(insight: ForecastInsight): Int {
    val reference = insight.referenceCondition
    val target = insight.targetCondition
    val improves = reference != null && target != null && target.severityRank < reference.severityRank
    return when (target) {
        WeatherCondition.FOG -> R.string.meteo_forecast_insight_title_weather_fog
        WeatherCondition.THUNDERSTORM -> R.string.meteo_forecast_insight_title_weather_thunderstorm
        WeatherCondition.FREEZING_RAIN -> R.string.meteo_forecast_insight_title_weather_freezing_rain
        WeatherCondition.SNOW,
        WeatherCondition.SNOW_SHOWERS -> R.string.meteo_forecast_insight_title_weather_snow
        else -> when {
            improves -> R.string.meteo_forecast_insight_title_weather_improving
            insight.level == ForecastInsightLevel.INFO -> R.string.meteo_forecast_insight_title_weather_change
            else -> R.string.meteo_forecast_insight_title_weather_worsening
        }
    }
}

internal fun primaryDivergenceReason(reasons: Set<DivergenceReason>): DivergenceReason? =
    listOf(
        DivergenceReason.PRECIPITATION,
        DivergenceReason.WIND,
        DivergenceReason.TEMPERATURE,
        DivergenceReason.CONDITION
    ).firstOrNull { it in reasons }
