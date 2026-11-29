package com.yten0chek.weatherreportandroid.feature.settings.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository

fun settingsViewModelFactory(repository: SettingsRepository, onBackAction: () -> Unit): ViewModelProvider.Factory =
    viewModelFactory {
        initializer {
            SettingsViewModel(repository, onBackAction)
        }
    }