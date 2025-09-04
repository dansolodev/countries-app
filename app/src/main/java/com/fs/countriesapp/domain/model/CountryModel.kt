package com.fs.countriesapp.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class CountryModel(
    val flagPng: String,
    val flagSvg: String,
    val nameCommon: String,
    val nameOfficial: String,
    val population: String
)
