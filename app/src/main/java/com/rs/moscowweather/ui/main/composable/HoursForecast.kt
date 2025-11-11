package com.rs.moscowweather.ui.main.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.rs.moscowweather.R
import com.rs.moscowweather.domain.HourForecast
import com.rs.moscowweather.domain.HourItems


@Composable
fun HoursForecast(itemsForecast: HourItems){
    Card(Modifier.padding(8.dp)) {
        Text(stringResource(R.string.hours_forecast), Modifier.padding(horizontal = 12.dp, vertical = 8.dp))

        LazyRow(
            Modifier.fillMaxWidth(). padding(start = 12.dp, end = 12.dp, bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(items = itemsForecast, itemContent = { item ->
                ForecastItem(item.hour, item.iconUrl, item.temperature)
            })
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HoursForecastPreview(){
    val items = listOf(
        HourForecast("00:00", "https://cdn.weatherapi.com/weather/64x64/day/116.png", "3.1"),
        HourForecast("02:00", "https://cdn.weatherapi.com/weather/64x64/day/113.png", "5.5"),
        HourForecast("03:00", "https://cdn.weatherapi.com/weather/64x64/day/116.png", "11.9"),
    )
    HoursForecast(items)
}

@Composable
fun ForecastItem(hour: String, iconUrl: String, temperature: String){
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(hour)
        AsyncImage(iconUrl, null, Modifier.padding(horizontal = 8.dp, vertical = 4.dp).height(32.dp).width(32.dp))
        Text(temperature)
    }
}