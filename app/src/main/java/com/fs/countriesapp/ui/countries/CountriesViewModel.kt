package com.fs.countriesapp.ui.countries

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fs.countriesapp.data.repository.CountriesRemoteRepository
import com.fs.countriesapp.ui.countries.model.CountriesState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class CountriesViewModel @Inject constructor(
    private val repository: CountriesRemoteRepository
) : ViewModel() {

    private val _countriesState: MutableStateFlow<CountriesState> =
        MutableStateFlow(value = CountriesState.Idle)

    val countriesState: StateFlow<CountriesState> get() = _countriesState

    fun getCountries() {
        repository.getCountries()
            .onStart {
                _countriesState.update { CountriesState.Loading }
            }
            .onEach { countries ->
                _countriesState.update { CountriesState.Success(countries = countries.toImmutableList()) }
            }
            .catch {
                _countriesState.update { CountriesState.Error }
            }.launchIn(viewModelScope)
    }
}