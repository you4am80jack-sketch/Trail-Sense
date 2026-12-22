package com.kylecorry.trail_sense.tools.meteocompare.ui.citydetail

import com.kylecorry.trail_sense.tools.meteocompare.domain.model.VigilanceForecast

sealed interface VigilanceUiState {
    data object Idle : VigilanceUiState
    data object Loading : VigilanceUiState
    data class Loaded(val forecast: VigilanceForecast) : VigilanceUiState
}
