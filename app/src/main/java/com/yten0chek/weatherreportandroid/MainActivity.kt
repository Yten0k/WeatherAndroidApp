package com.yten0chek.weatherreportandroid

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.core.os.bundleOf
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.add
import androidx.fragment.app.commit
import androidx.lifecycle.lifecycleScope
import com.yten0chek.weatherreportandroid.feature.cityselection.di.DaggerCitySelectionComponent
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.model.City
import com.yten0chek.weatherreportandroid.feature.currentweather.ui.HomeFragment
import kotlinx.coroutines.launch

private const val DEFAULT_CITY = "Екатеринбург"
private const val DEFAULT_LATITUDE = 56.8333
private const val DEFAULT_LONGITUDE = 60.5833

class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            val citySelectionComponent = (application as App).appComponent?.let {
                DaggerCitySelectionComponent.factory()
                    .create(it)
            } ?: throw IllegalStateException()
            val citySelectionRepository = citySelectionComponent.citySelectionRepository

            lifecycleScope.launch {
                val city = citySelectionRepository.getDefault()

                if(city == null){
                    supportFragmentManager.commit {
                        setReorderingAllowed(true)
                        add<HomeFragment>(
                            R.id.fragment_container,
                            args = Bundle().apply {
                                putString("city", DEFAULT_CITY)
                                putDouble("latitude", DEFAULT_LATITUDE)
                                putDouble("longitude", DEFAULT_LONGITUDE)
                            }
                        )
                    }
                }
                else{
                    supportFragmentManager.commit {
                        setReorderingAllowed(true)
                        add<HomeFragment>(
                            R.id.fragment_container,
                            args = Bundle().apply {
                                putString("city", city.name)
                                putDouble("latitude", city.latitude)
                                putDouble("longitude", city.longitude)
                            }
                        )
                    }
                }
            }
        }
    }
}