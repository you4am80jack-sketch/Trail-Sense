package com.kylecorry.trail_sense.tools.meteocompare.core.units

import androidx.compose.runtime.staticCompositionLocalOf

/** Shared by Compose and Glance; no mutable global preference or converted domain copies. */
val LocalWeatherUnits = staticCompositionLocalOf { WeatherUnits() }
