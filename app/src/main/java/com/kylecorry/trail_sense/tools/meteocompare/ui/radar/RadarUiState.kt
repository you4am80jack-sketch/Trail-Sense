package com.kylecorry.trail_sense.tools.meteocompare.ui.radar

import com.kylecorry.trail_sense.tools.meteocompare.domain.model.City
import com.kylecorry.trail_sense.tools.meteocompare.domain.radar.RadarBaseTile
import com.kylecorry.trail_sense.tools.meteocompare.domain.radar.RadarFrame
import com.kylecorry.trail_sense.tools.meteocompare.domain.radar.RadarImage
import com.kylecorry.trail_sense.tools.meteocompare.domain.radar.RadarMetadata
import com.kylecorry.trail_sense.tools.meteocompare.domain.radar.RadarMode
import com.kylecorry.trail_sense.tools.meteocompare.domain.radar.RadarNowcast
import com.kylecorry.trail_sense.tools.meteocompare.domain.radar.RadarRange

enum class RadarErrorReason { CITY_NOT_FOUND, NETWORK }
enum class RadarNowcastReason { UNCERTAIN, ERROR }

sealed interface RadarUiState {
    data object Loading : RadarUiState

    data class Error(val reason: RadarErrorReason) : RadarUiState

    data class Ready(
        val city: City,
        val metadata: RadarMetadata,
        val frames: List<RadarFrame>,
        val selectedFrameIndex: Int,
        val displayImage: RadarImage?,
        val baseTiles: List<RadarBaseTile>,
        val range: RadarRange = RadarRange.NEAR,
        val mode: RadarMode = RadarMode.OBSERVATION,
        val horizonMinutes: Int = 30,
        val isPlaying: Boolean = false,
        val isImageLoading: Boolean = false,
        val isBaseLoading: Boolean = false,
        val isAnalyzing: Boolean = false,
        val isRecalculating: Boolean = false,
        val isFullscreen: Boolean = false,
        val nowcast: RadarNowcast? = null,
        val nowcastReason: RadarNowcastReason? = null,
        val recalculationFailed: Boolean = false
    ) : RadarUiState {
        val selectedFrame: RadarFrame get() = frames[selectedFrameIndex.coerceIn(frames.indices)]
        val projectionVisible: Boolean
            get() = mode == RadarMode.PROJECTION && nowcast != null && selectedFrameIndex == frames.lastIndex
    }
}
