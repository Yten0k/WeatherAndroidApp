package com.yten0chek.weatherreportandroid

import android.app.Application
import com.yten0chek.weatherreportandroid.app.di.AppContainer

class WeatherApp : Application() {
    val container : AppContainer = AppContainer()
}