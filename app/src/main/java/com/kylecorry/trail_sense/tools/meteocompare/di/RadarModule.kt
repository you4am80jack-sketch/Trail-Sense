package com.kylecorry.trail_sense.tools.meteocompare.di

import com.kylecorry.trail_sense.tools.meteocompare.data.radar.RadarRepository
import com.kylecorry.trail_sense.tools.meteocompare.data.radar.RainViewerRadarRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RadarModule {
    @Binds
    @Singleton
    abstract fun bindRadarRepository(impl: RainViewerRadarRepository): RadarRepository
}
