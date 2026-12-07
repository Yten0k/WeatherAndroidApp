package com.yten0chek.weatherreportandroid

import android.app.Application
import com.yten0chek.weatherreportandroid.app.di.AppComponent
import com.yten0chek.weatherreportandroid.app.di.DaggerAppComponent

class App : Application() {
    var appComponent: AppComponent? = null

    override fun onCreate() {
        super.onCreate()

        appComponent = DaggerAppComponent.factory().create(this)
    }
}