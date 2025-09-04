package com.fs.countriesapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.fs.countriesapp.R
import com.fs.countriesapp.ui.theme.CountriesAppTheme
import com.fs.countriesapp.ui.theme.Typography

@Composable
fun CountryItemComponent(
    imageUrl: String,
    name: String,
    detail: String,
    modifier: Modifier = Modifier,
    hasDivider: Boolean = false
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(space = 8.dp)
        ) {
            AsyncImage(
                model = imageUrl,
                contentDescription = stringResource(R.string.cd_flag_image_name, name),
                modifier = Modifier
                    .weight(weight = 0.3f)
                    .aspectRatio(1f)
                    .padding(4.dp)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(weight = 0.7f)
            ) {
                Text(
                    text = name,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    style = Typography.headlineMedium
                )
                Text(
                    text = detail,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    style = Typography.titleMedium
                )
            }
        }
        if (hasDivider) {
            HorizontalDivider(
                color = Color.Gray.copy(alpha = 0.5f),
                modifier = Modifier
                    .fillMaxWidth()
                    .width(width = 1.dp)
            )
        }
    }
}

@Preview(
    showBackground = true
)
@Composable
private fun CountryItemComponentPreview() {
    CountriesAppTheme {
        CountryItemComponent(
            imageUrl = "https://flagcdn.com/w320/jm.png",
            name = "México",
            detail = "10000"
        )
    }
}
