package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory

@AssistedFactory
interface HomeViewModelAssistedFactory {
    fun create(
        city: String,
        @Assisted("latitude") latitude: Double,
        @Assisted("longitude") longitude: Double
    ): HomeViewModelFactory
}