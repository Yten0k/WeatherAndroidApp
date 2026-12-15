package com.yten0chek.weatherreportandroid.feature.citieslist.di

import com.yten0chek.weatherreportandroid.feature.citieslist.domain.repository.GeocodingRepository

interface GeocodingDependencies {

    val geocodingRepository : GeocodingRepository
}