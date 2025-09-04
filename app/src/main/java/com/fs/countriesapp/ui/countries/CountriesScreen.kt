package com.fs.countriesapp.ui.countries

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fs.countriesapp.R
import com.fs.countriesapp.domain.model.CountryModel
import com.fs.countriesapp.ui.components.CountryItemComponent
import com.fs.countriesapp.ui.countries.model.CountriesState
import com.fs.countriesapp.ui.theme.CountriesAppTheme
import com.fs.countriesapp.ui.theme.Typography
import kotlinx.collections.immutable.persistentListOf

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CountriesScreen(
    state: CountriesState,
    onCountrySelected: (CountryModel) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(text = stringResource(R.string.app_name))
                },
                actions = {
                    Icon(
                        painter = painterResource(id = R.drawable.world_icon),
                        contentDescription = stringResource(id = R.string.app_name),
                        modifier = Modifier
                            .size(40.dp)
                            .padding(4.dp)
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(8.dp)
                .padding(innerPadding)
        ) {
            when (state) {
                is CountriesState.Idle, is CountriesState.Loading -> {
                    LoadingScreen()
                }

                is CountriesState.Error -> {
                    ErrorScreen()
                }

                is CountriesState.Success -> {
                    val countries = state.countries
                    LazyColumn(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        itemsIndexed(countries) { index, country ->
                            CountryItemComponent(
                                imageUrl = country.flagPng,
                                name = country.nameCommon,
                                detail = stringResource(
                                    id = R.string.population_label,
                                    country.population
                                ),
                                modifier = Modifier.clickable {
                                    onCountrySelected(country)
                                },
                                hasDivider = index != countries.size - 1
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun CountriesScreenPreview() {
    CountriesAppTheme {
        CountriesScreen(
            state = CountriesState.Success(
                countries = persistentListOf(
                    CountryModel(
                        flagPng = "https://flagcdn.com/w320/jm.png",
                        flagSvg = "https://flagcdn.com/w320/jm.png",
                        nameCommon = "México",
                        nameOfficial = "México",
                        population = "56789"
                    ),
                    CountryModel(
                        flagPng = "https://flagcdn.com/w320/jm.png",
                        flagSvg = "https://flagcdn.com/w320/jm.png",
                        nameCommon = "Jamaica",
                        nameOfficial = "Jamaica",
                        population = "65432"
                    )
                )
            ),
            onCountrySelected = { }
        )
    }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Preview(showBackground = true)
@Composable
fun LoadingScreenPreview() {
    CountriesAppTheme {
        LoadingScreen()
    }
}

@Composable
fun ErrorScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.error_unlink_wrong_icon),
            contentDescription = "",
            modifier = modifier.size(128.dp)
        )
        Text(
            text = stringResource(id = R.string.cd_error_message),
            modifier = Modifier.padding(top = 24.dp),
            textAlign = TextAlign.Center,
            style = Typography.headlineSmall
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ErrorScreenPreview() {
    CountriesAppTheme {
        ErrorScreen()
    }
}