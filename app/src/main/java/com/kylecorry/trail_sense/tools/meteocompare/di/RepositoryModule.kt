package com.kylecorry.trail_sense.tools.meteocompare.di

import com.kylecorry.trail_sense.tools.meteocompare.data.preferences.UserPreferencesRepositoryImpl
import com.kylecorry.trail_sense.tools.meteocompare.data.repository.BiasSampleRepositoryImpl
import com.kylecorry.trail_sense.tools.meteocompare.data.repository.CityRepositoryImpl
import com.kylecorry.trail_sense.tools.meteocompare.data.repository.ClimateNormalsRepositoryImpl
import com.kylecorry.trail_sense.tools.meteocompare.data.repository.ForecastEvolutionRepositoryImpl
import com.kylecorry.trail_sense.tools.meteocompare.data.repository.ForecastRepositoryImpl
import com.kylecorry.trail_sense.tools.meteocompare.data.repository.MarineRepositoryImpl
import com.kylecorry.trail_sense.tools.meteocompare.data.repository.VigilanceRepositoryImpl
import com.kylecorry.trail_sense.tools.meteocompare.data.repository.UvIndexRepositoryImpl
import com.kylecorry.trail_sense.tools.meteocompare.domain.repository.BiasSampleRepository
import com.kylecorry.trail_sense.tools.meteocompare.domain.repository.CityRepository
import com.kylecorry.trail_sense.tools.meteocompare.domain.repository.ClimateNormalsRepository
import com.kylecorry.trail_sense.tools.meteocompare.domain.repository.ForecastEvolutionRepository
import com.kylecorry.trail_sense.tools.meteocompare.domain.repository.ForecastRepository
import com.kylecorry.trail_sense.tools.meteocompare.domain.repository.MarineRepository
import com.kylecorry.trail_sense.tools.meteocompare.domain.repository.UserPreferencesRepository
import com.kylecorry.trail_sense.tools.meteocompare.domain.repository.VigilanceRepository
import com.kylecorry.trail_sense.tools.meteocompare.domain.repository.UvIndexRepository
import com.kylecorry.trail_sense.tools.meteocompare.domain.usecase.EqualWeighting
import com.kylecorry.trail_sense.tools.meteocompare.domain.usecase.ModelWeightingStrategy
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindForecastRepository(impl: ForecastRepositoryImpl): ForecastRepository

    @Binds
    @Singleton
    abstract fun bindForecastEvolutionRepository(
        impl: ForecastEvolutionRepositoryImpl
    ): ForecastEvolutionRepository

    @Binds
    @Singleton
    abstract fun bindCityRepository(impl: CityRepositoryImpl): CityRepository

    @Binds
    @Singleton
    abstract fun bindMarineRepository(impl: MarineRepositoryImpl): MarineRepository

    @Binds
    @Singleton
    abstract fun bindUvIndexRepository(impl: UvIndexRepositoryImpl): UvIndexRepository

    @Binds
    @Singleton
    abstract fun bindVigilanceRepository(impl: VigilanceRepositoryImpl): VigilanceRepository

    @Binds
    @Singleton
    abstract fun bindUserPreferencesRepository(
        impl: UserPreferencesRepositoryImpl
    ): UserPreferencesRepository

    @Binds
    @Singleton
    abstract fun bindClimateNormalsRepository(
        impl: ClimateNormalsRepositoryImpl
    ): ClimateNormalsRepository

    @Binds
    @Singleton
    abstract fun bindBiasSampleRepository(
        impl: BiasSampleRepositoryImpl
    ): BiasSampleRepository

    @Binds
    @Singleton
    abstract fun bindWeightingStrategy(impl: EqualWeighting): ModelWeightingStrategy
}
