package com.fs.countriesapp.data.model

import com.google.gson.annotations.SerializedName

data class FlagsResponse(
    @SerializedName(value = "png")
    val png: String? = null,
    @SerializedName(value = "svg")
    val svg: String? = null,
    @SerializedName(value = "alt")
    val alt: String? = null
)
