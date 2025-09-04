package com.fs.countriesapp.ui.countries.routes

import android.net.Uri
import com.fs.countriesapp.domain.model.CountryModel
import com.google.gson.Gson

sealed class CountryRoutes(val route: String) {
    object Main : CountryRoutes(route = "main")
    object Detail : CountryRoutes(route = "detail/{country}") {
        const val ARGUMENT_COUNTRY = "country"

        fun createRoute(countryModel: CountryModel): String {
            val json = Uri.encode(
                Gson().toJson(
                    countryModel
                )
            )
            return "detail/$json"
        }
    }
}
