package com.kylecorry.trail_sense.tools.meteocompare.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import com.kylecorry.trail_sense.tools.meteocompare.core.locale.conditionScenarioSummaryRes
import com.kylecorry.trail_sense.tools.meteocompare.core.locale.divergenceLabelRes
import com.kylecorry.trail_sense.tools.meteocompare.domain.model.DayConfidence
import com.kylecorry.trail_sense.tools.meteocompare.domain.util.ConditionDecision

@Composable
internal fun ForecastScenarioSummary(decision: ConditionDecision?) {
    conditionScenarioSummaryRes(decision)?.let {
        Text(stringResource(it), style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.testTag("forecast_scenario_summary"))
    }
}

/** Detailed surfaces list every strongly divergent dimension. Home has no divergence summary. */
@Composable
internal fun ForecastDivergenceSummary(day: DayConfidence?) {
    val dimensions = day?.strongDivergences.orEmpty()
    if (dimensions.isEmpty()) return
    val labels = dimensions.map { stringResource(divergenceLabelRes(it)) }
    val text = labels.joinToString(" · ")
    Text(text, style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.testTag("forecast_divergence_summary"))
}
