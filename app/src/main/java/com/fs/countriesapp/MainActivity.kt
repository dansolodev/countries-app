package com.fs.countriesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.fs.countriesapp.ui.countries.CountriesScreen
import com.fs.countriesapp.ui.countries.CountriesViewModel
import com.fs.countriesapp.ui.theme.CountriesAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: CountriesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        viewModel.getCountries()
        setContent {
            val state by viewModel.countriesState.collectAsState()
            CountriesAppTheme {
                CountriesScreen(state = state, onCountrySelected = { imageUrl, name -> })
            }
        }
    }
}
