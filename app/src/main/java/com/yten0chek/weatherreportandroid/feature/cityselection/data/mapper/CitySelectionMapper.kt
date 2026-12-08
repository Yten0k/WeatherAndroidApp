package com.yten0chek.weatherreportandroid.feature.cityselection.data.mapper

import com.yten0chek.weatherreportandroid.feature.cityselection.data.local.CityDto
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.model.City

fun CityDto.toDomain(): City? {
    if(this.name == null && this.latitude == null && this.longitude == null)
        return null
    return City(
        name = this.name?: throw IllegalStateException("invalid default save"),
        latitude = this.latitude?: throw IllegalStateException("invalid default save"),
        longitude = this.longitude?: throw IllegalStateException("invalid default save")
    )
}