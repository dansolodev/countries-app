package com.fs.countriesapp.data.model

import com.google.gson.annotations.SerializedName

data class NameResponse(
    @SerializedName(value = "common")
    val common: String? = null,
    @SerializedName(value = "official")
    val official: String? = null,
)
