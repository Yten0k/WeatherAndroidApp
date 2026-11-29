package com.yten0chek.weatherreportandroid.feature.settings.ui

import android.os.Bundle
import android.view.View
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.yten0chek.weatherreportandroid.core.presentation.BaseFragment
import com.yten0chek.weatherreportandroid.feature.settings.data.local.LocalDataStore
import com.yten0chek.weatherreportandroid.feature.settings.data.local.SettingsLocalDataStore
import com.yten0chek.weatherreportandroid.feature.settings.data.repository.SettingsRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository

class SettingsFragment : BaseFragment() {

    @Composable
    override fun Content() {

        val settingsLocalDataStore: LocalDataStore =
            SettingsLocalDataStore(requireContext().applicationContext)

        val settingsRepository: SettingsRepository = SettingsRepositoryImpl(settingsLocalDataStore)

        val settingsViewModelFactory = settingsViewModelFactory(settingsRepository) { onBackAction() }

        val viewModel: SettingsViewModel = viewModel(factory = settingsViewModelFactory)
        val state by viewModel.state.collectAsStateWithLifecycle()

        SettingsScreen(
            state = state,
            onAction = viewModel::onAction
        )
    }

    fun onBackAction() {
        parentFragmentManager.popBackStack()
    }
}