package com.kylecorry.trail_sense.tools.meteocompare.ui.citydetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kylecorry.trail_sense.R
import com.kylecorry.trail_sense.tools.meteocompare.core.locale.LocalClockFormatPreference
import com.kylecorry.trail_sense.tools.meteocompare.core.locale.WeatherTimeFormat
import com.kylecorry.trail_sense.tools.meteocompare.core.units.WeatherUnits
import com.kylecorry.trail_sense.tools.meteocompare.domain.util.DailyConvectivePotential
import com.kylecorry.trail_sense.tools.meteocompare.domain.util.ThermalAnomalyBand
import java.time.ZoneId

internal fun thermalAnomalyBandLabel(band: ThermalAnomalyBand): Int = when (band) {
    ThermalAnomalyBand.MUCH_COOLER -> R.string.meteo_local_thermal_much_cooler
    ThermalAnomalyBand.COOLER -> R.string.meteo_local_thermal_cooler
    ThermalAnomalyBand.NEAR_REFERENCE -> R.string.meteo_local_thermal_near
    ThermalAnomalyBand.WARMER -> R.string.meteo_local_thermal_warmer
    ThermalAnomalyBand.MUCH_WARMER -> R.string.meteo_local_thermal_much_warmer
}

@Composable
internal fun ConvectivePotentialSummary(potential: DailyConvectivePotential, zone: ZoneId, units: WeatherUnits) {
    val locale = LocalConfiguration.current.locales[0]
    val clock = WeatherTimeFormat.clock(locale, LocalClockFormatPreference.current)
    Column(Modifier.testTag("convective_potential"), verticalArrangement = Arrangement.spacedBy(3.dp)) {
        val peak = potential.peakCape
        if (peak == null) {
            AdaptationCaption(stringResource(R.string.meteo_convective_cape_unavailable))
        } else {
            Text(stringResource(R.string.meteo_convective_cape_peak, units.number(peak.capeMedian, locale = locale),
                units.number(peak.capeMin, locale = locale), units.number(peak.capeMax, locale = locale),
                peak.instant.atZone(zone).format(clock)), style = MaterialTheme.typography.bodyMedium)
            AdaptationCaption(stringResource(R.string.meteo_convective_cape_coverage, peak.capeModelCount, peak.modelCount, potential.capeHours))
        }
        val signal = potential.strongestSignal
        if (signal != null) {
            val title = signalLabel(signal.signal)
            Text("${signal.instant.atZone(zone).format(clock)} · ${stringResource(title)}", style = MaterialTheme.typography.bodyMedium)
            AdaptationCaption(stringResource(R.string.meteo_convective_signal_counts, signal.unstableModelCount,
                signal.capeModelCount, signal.coLocatedWetModelCount, signal.thunderstormModelCount, signal.weatherCodeModelCount, signal.unstablePrecipitationModelCount))
        } else if (peak != null) {
            AdaptationCaption(stringResource(R.string.meteo_convective_signal_none))
        }
    }
}

@Composable
internal fun AdaptationCaption(text: String) {
    Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
}
