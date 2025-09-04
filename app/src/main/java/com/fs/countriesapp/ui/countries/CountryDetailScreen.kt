package com.fs.countriesapp.ui.countries

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.fs.countriesapp.R
import com.fs.countriesapp.ui.theme.CountriesAppTheme
import com.fs.countriesapp.ui.theme.Typography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CountryDetailScreen(
    onBackPressed: () -> Unit,
    imageUrl: String,
    officialName: String,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(text = stringResource(R.string.app_name))
                },
                navigationIcon = {
                    IconButton(onClick = { onBackPressed() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(id = R.string.cd_arrow_back)
                        )
                    }
                },
                actions = {
                    Icon(
                        painter = painterResource(id = R.drawable.world_icon),
                        contentDescription = stringResource(id = R.string.app_name),
                        modifier = Modifier
                            .size(size = 40.dp)
                            .padding(all = 4.dp)
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(all = 16.dp)
                .padding(paddingValues = innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            AsyncImage(
                model = imageUrl,
                contentDescription = stringResource(R.string.cd_flag_image_name, officialName),
                modifier = Modifier
                    .aspectRatio(ratio = 1f)
                    .padding(all = 16.dp)
            )
            Text(
                text = officialName,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                style = Typography.headlineLarge
            )

        }
    }
}

@Preview(
    showBackground = true
)
@Composable
private fun CountryDetailScreenPreview() {
    CountriesAppTheme {
        CountryDetailScreen(
            onBackPressed = {},
            imageUrl = "https://flagcdn.com/w320/jm.png",
            officialName = "México"
        )
    }
}
