package com.kylecorry.trail_sense.tools.meteocompare.data.worker

import com.kylecorry.trail_sense.tools.meteocompare.domain.repository.CityRepository
import com.kylecorry.trail_sense.tools.meteocompare.domain.repository.UserPreferencesRepository
import com.kylecorry.trail_sense.tools.meteocompare.domain.usecase.BootstrapBiasHistoryUseCase
import com.kylecorry.trail_sense.tools.meteocompare.domain.usecase.FetchBiasObservationsUseCase
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/**
 * Bridge Hilt → [BiasRefreshWorker]. Un CoroutineWorker n'est PAS une
 * @AndroidEntryPoint et le projet a fait le choix de NE PAS ajouter
 * `androidx.hilt:hilt-work` — même pattern que pour le widget. On récupère
 * les dépendances via
 *
 *   EntryPointAccessors.fromApplication(context, BiasRefreshEntryPoint::class.java)
 *
 * Installé dans [SingletonComponent] parce que ce qu'on expose (repositories
 * + use case) est déjà `@Singleton` et vit à l'échelle de l'app.
 *
 * Voir le KDoc de [com.kylecorry.trail_sense.tools.meteocompare.widget.WidgetEntryPoint] pour le
 * rationnel technique complet du pattern.
 */
@EntryPoint
@InstallIn(SingletonComponent::class)
internal interface BiasRefreshEntryPoint {
    fun cityRepository(): CityRepository
    fun fetchBiasObservationsUseCase(): FetchBiasObservationsUseCase
    fun bootstrapBiasHistoryUseCase(): BootstrapBiasHistoryUseCase
    fun userPreferencesRepository(): UserPreferencesRepository

}
