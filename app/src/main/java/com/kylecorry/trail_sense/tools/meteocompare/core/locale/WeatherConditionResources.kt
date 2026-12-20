package com.kylecorry.trail_sense.tools.meteocompare.core.locale

import androidx.annotation.StringRes
import com.kylecorry.trail_sense.R
import com.kylecorry.trail_sense.tools.meteocompare.domain.model.WeatherCondition
import com.kylecorry.trail_sense.tools.meteocompare.domain.util.ConditionDecision
import com.kylecorry.trail_sense.tools.meteocompare.domain.util.ConditionReason
import com.kylecorry.trail_sense.tools.meteocompare.domain.util.ConditionStatus
import com.kylecorry.trail_sense.tools.meteocompare.domain.util.ConditionWindowKind
import com.kylecorry.trail_sense.tools.meteocompare.domain.util.PrecipitationEvidence
import com.kylecorry.trail_sense.tools.meteocompare.domain.util.hasCorroboratedOccurrence
import com.kylecorry.trail_sense.tools.meteocompare.domain.util.publicForecastCondition
import com.kylecorry.trail_sense.tools.meteocompare.domain.util.PublicForecastQualifier
import com.kylecorry.trail_sense.tools.meteocompare.domain.model.DivergentForecastDimension

/**
 * Source unique du libellé localisé associé à une condition météo.
 *
 * Ce mapping est partagé par Compose, l'accessibilité et les widgets Glance.
 * Une condition absente est traitée comme inconnue, ce qui couvre aussi les
 * caches antérieurs à l'ajout de la condition courante.
 */
@StringRes
internal fun weatherConditionLabelRes(condition: WeatherCondition?): Int = when (condition) {
    WeatherCondition.CLEAR -> R.string.meteo_weather_clear
    WeatherCondition.MAINLY_CLEAR -> R.string.meteo_weather_mainly_clear
    WeatherCondition.PARTLY_CLOUDY -> R.string.meteo_weather_partly_cloudy
    WeatherCondition.VEILED -> R.string.meteo_weather_veiled
    WeatherCondition.OVERCAST -> R.string.meteo_weather_overcast
    WeatherCondition.FOG -> R.string.meteo_weather_fog
    WeatherCondition.DRIZZLE -> R.string.meteo_weather_drizzle
    WeatherCondition.RAIN -> R.string.meteo_weather_rain
    WeatherCondition.FREEZING_RAIN -> R.string.meteo_weather_freezing_rain
    WeatherCondition.SNOW -> R.string.meteo_weather_snow
    WeatherCondition.RAIN_SHOWERS -> R.string.meteo_weather_rain_showers
    WeatherCondition.SNOW_SHOWERS -> R.string.meteo_weather_snow_showers
    WeatherCondition.THUNDERSTORM -> R.string.meteo_weather_thunderstorm
    WeatherCondition.LIQUID_PRECIPITATION_UNCERTAIN -> R.string.meteo_weather_rain
    WeatherCondition.FROZEN_PRECIPITATION_UNCERTAIN -> R.string.meteo_weather_snow
    WeatherCondition.PRECIPITATION_TYPE_UNCERTAIN -> R.string.meteo_weather_precip_type_uncertain
    WeatherCondition.UNKNOWN,
    null -> R.string.meteo_weather_unknown
}

/** Main label shared by all surfaces, including missing and ambiguous forecasts. */
@StringRes
internal fun forecastConditionLabelRes(condition: WeatherCondition?, decision: ConditionDecision?): Int {
    val public = publicForecastCondition(condition, decision)
    return when {
        decision?.status == ConditionStatus.UNAVAILABLE -> R.string.meteo_condition_forecast_unavailable
        public.qualifier == PublicForecastQualifier.PRECIPITATION_PROBABLE ->
            if (public.condition == WeatherCondition.LIQUID_PRECIPITATION_UNCERTAIN) R.string.meteo_public_rain_likely else R.string.meteo_public_precip_likely
        public.qualifier == PublicForecastQualifier.PRECIPITATION_POSSIBLE -> {
            val possible = if (public.condition?.isSky == true) public.secondaryCondition else public.condition
            when (possible) {
                WeatherCondition.SNOW, WeatherCondition.SNOW_SHOWERS, WeatherCondition.FROZEN_PRECIPITATION_UNCERTAIN ->
                    if (public.condition == WeatherCondition.OVERCAST) R.string.meteo_public_cloudy_snow_possible else R.string.meteo_public_snow_possible
                WeatherCondition.FREEZING_RAIN -> R.string.meteo_public_freezing_possible
                WeatherCondition.THUNDERSTORM -> R.string.meteo_public_thunder_possible
                WeatherCondition.RAIN, WeatherCondition.RAIN_SHOWERS, WeatherCondition.DRIZZLE, WeatherCondition.LIQUID_PRECIPITATION_UNCERTAIN -> when {
                    public.condition == WeatherCondition.OVERCAST -> R.string.meteo_public_cloudy_precip_possible
                    public.condition?.isSky == true && decision?.timeWindow?.kind == ConditionWindowKind.PERIOD && decision.skyVoteShares.size > 1 -> R.string.meteo_public_variable_rain_possible
                    else -> R.string.meteo_public_rain_possible
                }
                else -> R.string.meteo_public_precip_possible
            }
        }
        public.qualifier == PublicForecastQualifier.VARIABLE_SKY -> R.string.meteo_condition_variable_sky
        public.qualifier == PublicForecastQualifier.VARIABLE_WITH_PRECIPITATION ->
            if (public.secondaryCondition in setOf(WeatherCondition.RAIN, WeatherCondition.RAIN_SHOWERS, WeatherCondition.DRIZZLE, WeatherCondition.LIQUID_PRECIPITATION_UNCERTAIN)) R.string.meteo_public_variable_rain else R.string.meteo_public_variable_precip
        public.qualifier == PublicForecastQualifier.TRACE_POSSIBLE -> weatherConditionLabelRes(public.condition)
        decision?.reasons?.contains(ConditionReason.SKY_INTERPOLATION) == true -> R.string.meteo_condition_variable_sky
        public.condition != null && public.condition != WeatherCondition.UNKNOWN -> weatherConditionLabelRes(public.condition)
        decision?.precipitationEvidence == PrecipitationEvidence.WET -> R.string.meteo_weather_precip_type_uncertain
        decision?.status == ConditionStatus.AMBIGUOUS -> R.string.meteo_condition_explanation_no_condition
        else -> R.string.meteo_condition_forecast_unavailable
    }
}

/** Describes the corroborated occurrence, never the accuracy of the exact subtype. */
@StringRes
internal fun conditionScenarioSummaryRes(decision: ConditionDecision?): Int? {
    val qualifier = publicForecastCondition(decision?.condition, decision).qualifier
    return when {
        decision?.status == ConditionStatus.INCOMPLETE -> R.string.meteo_condition_partial_data_short
        qualifier == PublicForecastQualifier.TRACE_POSSIBLE -> R.string.meteo_public_trace_possible
        qualifier != PublicForecastQualifier.NORMAL -> null
        hasCorroboratedOccurrence(decision) && decision?.precipitationEvidence == PrecipitationEvidence.WET -> R.string.meteo_condition_wet_agreement_short
        hasCorroboratedOccurrence(decision) && decision?.precipitationEvidence == PrecipitationEvidence.DRY -> R.string.meteo_condition_dry_agreement_short
        else -> null
    }
}

@StringRes
internal fun divergenceLabelRes(dimension: DivergentForecastDimension): Int =
    when (dimension) {
        DivergentForecastDimension.TEMP_MAX -> R.string.meteo_divergence_temp_max
        DivergentForecastDimension.TEMP_MIN -> R.string.meteo_divergence_temp_min
        DivergentForecastDimension.PRECIPITATION_OCCURRENCE -> R.string.meteo_divergence_precip_occurrence
        DivergentForecastDimension.PRECIPITATION_AMOUNT -> R.string.meteo_divergence_precip_amount
        DivergentForecastDimension.WIND -> R.string.meteo_divergence_wind
        DivergentForecastDimension.GUSTS -> R.string.meteo_divergence_gusts
        DivergentForecastDimension.PRECIPITATION_TYPE -> R.string.meteo_divergence_precip_type
    }
