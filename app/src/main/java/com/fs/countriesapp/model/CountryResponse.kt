package com.fs.countriesapp.model

import com.google.gson.annotations.SerializedName

data class CountryResponse(
    @SerializedName(value = "flags")
    val flags: FlagsResponse? = null,
    @SerializedName(value = "name")
    val name: NameResponse? = null,
    @SerializedName(value = "population")
    val population: Long? = null
)
