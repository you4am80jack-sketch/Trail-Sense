package com.kylecorry.trail_sense.tools.meteocompare.domain.repository

import com.kylecorry.trail_sense.tools.meteocompare.domain.model.City
import com.kylecorry.trail_sense.tools.meteocompare.domain.model.UvForecast

/** Cache-aware, coalesced per-location UV lookup. No refresh flag by design. */
interface UvIndexRepository {
    suspend fun get(city: City): UvForecast?
}
