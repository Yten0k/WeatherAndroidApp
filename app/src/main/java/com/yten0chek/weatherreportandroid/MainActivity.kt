package com.yten0chek.weatherreportandroid

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.core.os.bundleOf
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.add
import androidx.fragment.app.commit
import com.yten0chek.weatherreportandroid.feature.currentweather.ui.HomeFragment

private const val DEFAULT_CITY = "Екатеринбург"

class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            supportFragmentManager.commit {
                setReorderingAllowed(true)
                add<HomeFragment>(
                    R.id.fragment_container,
                    args = Bundle().apply {
                        putString("city", DEFAULT_CITY)
                    }
                )
            }
        }
    }
}