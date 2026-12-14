package com.yten0chek.weatherreportandroid

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.add
import androidx.fragment.app.commit
import androidx.lifecycle.lifecycleScope
import com.yten0chek.weatherreportandroid.core.presentation.launchSafe
import com.yten0chek.weatherreportandroid.feature.cityselection.di.DaggerCitySelectionComponent
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.repository.CitySelectionRepository
import com.yten0chek.weatherreportandroid.feature.cityselection.ui.CitySelectionFragment
import com.yten0chek.weatherreportandroid.feature.currentweather.ui.HomeFragment
import javax.inject.Inject

class MainActivity : FragmentActivity() {

    private var citySelectionRepository: CitySelectionRepository? = null

    @Inject
    fun injectRepository(repository: CitySelectionRepository) {
        citySelectionRepository = repository
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            val appComponent = checkNotNull((application as App).appComponent)

            DaggerCitySelectionComponent.factory()
                .create(appComponent)
                .inject(this)

            val repository = checkNotNull(citySelectionRepository)

            lifecycleScope.launchSafe(
                onError = {
                    showErrorToast()
                    openCitySelectionFragment()
                }
            ) {
                val city = repository.getDefault()

                if (city == null) {
                    openCitySelectionFragment()
                } else {
                    openWeatherFragment(city.name, city.latitude, city.longitude)
                }
            }
        }
    }

    private fun openWeatherFragment(name: String, latitude: Double, longitude: Double) {
        supportFragmentManager.commit {
            setReorderingAllowed(true)
            add<HomeFragment>(
                R.id.fragment_container,
                args = Bundle().apply {
                    putString("city", name)
                    putDouble("latitude", latitude)
                    putDouble("longitude", longitude)
                }
            )
        }
    }

    private fun openCitySelectionFragment(){
        supportFragmentManager.commit {
            setReorderingAllowed(true)
            add<CitySelectionFragment>(R.id.fragment_container)
        }
    }


    private fun showErrorToast() {
        Toast.makeText(
            this,
            "Не удалось загрузить сохранённый город",
            Toast.LENGTH_LONG,
        ).show()
    }
}