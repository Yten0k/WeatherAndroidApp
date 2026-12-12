package com.yten0chek.weatherreportandroid.feature.citieslist.data.mapper

import com.yten0chek.weatherreportandroid.feature.citieslist.data.remote.dto.GeocodingResponseDto
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.model.City

fun GeocodingResponseDto.toDomain(): List<City> {
    return results.orEmpty()
        .distinctBy { Triple(it.name, it.region, it.country) }
        .map { city ->
        City(
            id = city.id,
            name = city.name,
            latitude = city.latitude,
            longitude = city.longitude,
            region = city.region,
            country = city.country,
        )
    }
}