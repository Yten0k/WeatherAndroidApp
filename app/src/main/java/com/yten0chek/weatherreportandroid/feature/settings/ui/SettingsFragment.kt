package com.yten0chek.weatherreportandroid.feature.settings.ui

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.yten0chek.weatherreportandroid.App
import com.yten0chek.weatherreportandroid.core.presentation.base.BaseFragment
import com.yten0chek.weatherreportandroid.core.presentation.ViewModelFactory
import com.yten0chek.weatherreportandroid.feature.settings.di.DaggerSettingsComponent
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