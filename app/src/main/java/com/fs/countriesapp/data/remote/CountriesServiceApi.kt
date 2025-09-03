package com.fs.countriesapp.data.remote

import com.fs.countriesapp.data.model.CountryResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface CountriesServiceApi {
    @GET("/v3.1/all")
    suspend fun getCountries(
        @Query(value = "fields") fields: List<String>
    ): List<CountryResponse>
}
