package com.fs.countriesapp.data.repository

import com.fs.countriesapp.data.remote.CountriesServiceApi
import com.fs.countriesapp.domain.model.CountryModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject
import kotlin.coroutines.CoroutineContext

class CountriesRemoteRepository @Inject constructor(
    private val api: CountriesServiceApi,
    private val coroutineContext: CoroutineContext
) {

    fun getCountries(): Flow<List<CountryModel>> = flow {
        val response = api.getCountries(fields = listOf("name", "population", "flags"))
        val countries = response.map { countryResponse ->
            CountryModel(
                flagPng = countryResponse.flags?.png.orEmpty(),
                flagSvg = countryResponse.flags?.svg.orEmpty(),
                nameCommon = countryResponse.name?.common.orEmpty(),
                nameOfficial = countryResponse.name?.official.orEmpty(),
                population = countryResponse.population.toString()
            )
        }.sortedBy { it.nameOfficial }

        emit(countries)
    }.catch { exception ->
        throw exception
    }.flowOn(coroutineContext)

}
