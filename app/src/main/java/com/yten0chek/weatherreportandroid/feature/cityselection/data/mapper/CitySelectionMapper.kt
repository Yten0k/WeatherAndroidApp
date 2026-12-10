package com.yten0chek.weatherreportandroid.feature.cityselection.data.mapper

import com.yten0chek.weatherreportandroid.feature.cityselection.data.local.CityDto
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.model.City

fun CityDto.toDomain(): City? {
    return if (name == null && latitude == null && longitude == null) null else City(
        name = checkNotNull(name),
        latitude = checkNotNull(latitude),
        longitude = checkNotNull(longitude)
    )
}