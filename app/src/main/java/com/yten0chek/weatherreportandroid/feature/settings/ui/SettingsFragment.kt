package com.yten0chek.weatherreportandroid.feature.settings.ui

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.yten0chek.weatherreportandroid.App
import com.yten0chek.weatherreportandroid.core.presentation.BaseFragment
import com.yten0chek.weatherreportandroid.core.presentation.ViewModelFactory
import com.yten0chek.weatherreportandroid.feature.settings.data.local.LocalDataStore
import com.yten0chek.weatherreportandroid.feature.settings.data.local.SettingsLocalDataStore
import com.yten0chek.weatherreportandroid.feature.settings.data.repository.SettingsRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.settings.di.DaggerSettingsComponent
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository
import javax.inject.Inject

class SettingsFragment : BaseFragment() {

    @Inject
    lateinit var viewModelFactory: ViewModelFactory

    override fun onAttach(context: Context) {
        super.onAttach(context)

        (context.applicationContext as App).appComponent?.let {
            checkNotNull(
                DaggerSettingsComponent.factory()
                    .create(it)
                    .inject(this)
            )
        }
    }

    private val viewModel: SettingsViewModel by viewModels {
        viewModelFactory
    }

    @Composable
    override fun Content() {
        val state by viewModel.state.collectAsStateWithLifecycle()

        LaunchedEffect(state.effect) {
            when (state.effect) {
                SettingsUiEffect.OnBack -> {
                    onBackAction()
                    viewModel.onAction(SettingsUiAction.EffectHandled)
                }
                null -> Unit
            }

        }

        SettingsScreen(
            state = state,
            onAction = viewModel::onAction
        )
    }

    private fun onBackAction() {
        parentFragmentManager.popBackStack()
    }
}