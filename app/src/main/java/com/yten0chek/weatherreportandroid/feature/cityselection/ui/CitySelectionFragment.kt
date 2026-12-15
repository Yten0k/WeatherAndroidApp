package com.yten0chek.weatherreportandroid.feature.cityselection.ui

import android.content.Context
import android.os.Bundle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.yten0chek.weatherreportandroid.App
import com.yten0chek.weatherreportandroid.R
import com.yten0chek.weatherreportandroid.core.presentation.base.BaseFragment
import com.yten0chek.weatherreportandroid.core.presentation.ViewModelFactory
import com.yten0chek.weatherreportandroid.feature.citieslist.ui.CitiesListFragment
import com.yten0chek.weatherreportandroid.feature.cityselection.di.DaggerCitySelectionComponent
import com.yten0chek.weatherreportandroid.feature.currentweather.ui.HomeFragment
import com.yten0chek.weatherreportandroid.feature.settings.ui.SettingsFragment
import javax.inject.Inject
import kotlin.getValue

class CitySelectionFragment : BaseFragment() {
    @Inject
    lateinit var viewModelFactory: ViewModelFactory

    override fun onAttach(context: Context) {
        super.onAttach(context)

        (context.applicationContext as App).appComponent?.let {
            checkNotNull(
                DaggerCitySelectionComponent.factory()
                    .create(it)
                    .inject(this)
            )
        }
    }

    private val viewModel: CitySelectionViewModel by viewModels {
        viewModelFactory
    }

    override fun onResume() {
        super.onResume()
        viewModel.onAction(CitySelectionUiAction.UiAllRefresh)
    }

    @Composable
    override fun Content() {
        val state by viewModel.state.collectAsStateWithLifecycle()

        LaunchedEffect(state.effect) {
            when (val effect = state.effect) {
                CitySelectionUiEffect.OnCityList -> {
                    openCityList()
                    viewModel.onAction(CitySelectionUiAction.EffectHandled)
                }

                is CitySelectionUiEffect.OnSelectCity -> {
                    openCity(effect.id)
                    viewModel.onAction(CitySelectionUiAction.EffectHandled)
                }

                CitySelectionUiEffect.OnSettings -> {
                    openSettings()
                    viewModel.onAction(CitySelectionUiAction.EffectHandled)
                }

                null -> Unit
            }
        }

        CitySelectionScreen(state, viewModel::onAction)
    }

    private fun openSettings(){
        parentFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.fragment_container, SettingsFragment())
            .addToBackStack(null)
            .commit()
    }

    private fun openCity(id : Long){
        val city = viewModel.state.value.cities
            .firstOrNull{it.id == id}
            ?: return

        val homeFragment = HomeFragment().apply {
            arguments = Bundle().apply {
                putString("city", city.name)
                putDouble("latitude", city.latitude)
                putDouble("longitude", city.longitude)
            }
        }

        parentFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.fragment_container, homeFragment)
            .addToBackStack(null)
            .commit()
    }

    private fun openCityList(){
        parentFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.fragment_container, CitiesListFragment())
            .addToBackStack(null)
            .commit()
    }
}