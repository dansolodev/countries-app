package com.fs.countriesapp

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.fs.countriesapp.domain.model.CountryModel
import com.fs.countriesapp.ui.countries.CountriesScreen
import com.fs.countriesapp.ui.countries.CountriesViewModel
import com.fs.countriesapp.ui.countries.CountryDetailScreen
import com.fs.countriesapp.ui.countries.routes.CountryRoutes
import com.fs.countriesapp.ui.countries.routes.CountryRoutes.Detail.ARGUMENT_COUNTRY
import com.fs.countriesapp.ui.theme.CountriesAppTheme
import com.google.gson.Gson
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
            val navController = rememberNavController()
            CountriesAppTheme {
                NavHost(
                    navController = navController,
                    startDestination = CountryRoutes.Main.route
                ) {
                    composable(route = CountryRoutes.Main.route) {
                        CountriesScreen(
                            state = state,
                            onCountrySelected = { country ->
                                navController.navigate(
                                    route = CountryRoutes.Detail.createRoute(countryModel = country)
                                )
                            }
                        )
                    }
                    composable(
                        route = CountryRoutes.Detail.route,
                        arguments = listOf(
                            navArgument(name = ARGUMENT_COUNTRY) { type = NavType.StringType }
                        )
                    ) { backStackEntry ->
                        BackHandler {
                            navController.popBackStack()
                        }
                        val json = backStackEntry.arguments?.getString(ARGUMENT_COUNTRY)

                        if (json.isNullOrBlank().not()) {
                            val country =
                                Gson().fromJson(Uri.decode(json), CountryModel::class.java)
                            CountryDetailScreen(
                                onBackPressed = {
                                    navController.popBackStack()
                                },
                                countryModel = country
                            )
                        }
                    }
                }
            }
        }
    }
}
