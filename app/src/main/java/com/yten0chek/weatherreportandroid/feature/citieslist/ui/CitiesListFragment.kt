package com.yten0chek.weatherreportandroid.feature.citieslist.ui

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.yten0chek.weatherreportandroid.App
import com.yten0chek.weatherreportandroid.core.presentation.BaseFragment
import com.yten0chek.weatherreportandroid.core.presentation.ViewModelFactory
import com.yten0chek.weatherreportandroid.feature.citieslist.di.DaggerGeocodingComponent
import com.yten0chek.weatherreportandroid.feature.settings.di.DaggerSettingsComponent
import javax.inject.Inject

class CitiesListFragment : BaseFragment() {

    @Inject
    lateinit var viewModelFactory: ViewModelFactory

    override fun onAttach(context: Context) {
        super.onAttach(context)

        (context.applicationContext as App).appComponent?.let {
            checkNotNull(
                DaggerGeocodingComponent.factory()
                    .create(it)
                    .inject(this)
            )
        }
    }

    private val viewModel : CitiesListViewModel by viewModels{
        viewModelFactory
    }

    @Composable
    override fun Content() {
        val state by viewModel.state.collectAsStateWithLifecycle()

        LaunchedEffect(state.effect) {
            when(state.effect){
                CitiesListUiEffect.OnBack -> {
                    onBackAction()
                    viewModel.onAction(CitiesListUiAction.UiBackAction)
                }
                null -> Unit
            }
        }

        CitiesListScreen(state, viewModel::onAction)
    }

    private fun onBackAction() {
        parentFragmentManager.popBackStack()
    }
}