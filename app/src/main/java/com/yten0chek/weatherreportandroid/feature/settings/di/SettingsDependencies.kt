package com.yten0chek.weatherreportandroid.feature.settings.di

import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository

interface SettingsExternalDependencies {
    val settingsRepository: SettingsRepository
}