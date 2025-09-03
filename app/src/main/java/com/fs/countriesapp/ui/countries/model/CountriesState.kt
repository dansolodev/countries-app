package com.fs.countriesapp.ui.countries.model

import com.fs.countriesapp.domain.model.CountryModel

sealed class CountriesState {
    data object Idle : CountriesState()
    data object Loading : CountriesState()
    data object Error : CountriesState()
    data class Success(val countries: List<CountryModel>) : CountriesState()
}
