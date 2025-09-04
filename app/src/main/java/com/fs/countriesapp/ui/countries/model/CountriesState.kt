package com.fs.countriesapp.ui.countries.model

import com.fs.countriesapp.domain.model.CountryModel
import kotlinx.collections.immutable.ImmutableList

sealed class CountriesState {
    data object Idle : CountriesState()
    data object Loading : CountriesState()
    data object Error : CountriesState()
    data class Success(val countries: ImmutableList<CountryModel>) : CountriesState()
}
