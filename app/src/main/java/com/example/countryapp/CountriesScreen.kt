package com.example.countryapp

import android.icu.number.Scale
import android.util.Size
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import coil.size.Precision
import java.nio.file.WatchEvent

@Composable
fun CountriesScreen(countryData: List<Data>) {
    LazyColumn (modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ){
        items(countryData.filterNotNull()){countryData ->
            CountryItem(countryData)
        }
    }
}

@Composable
fun CountryItem(countryData: Data){
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ){

            Image(
                painter = rememberAsyncImagePainter(
                    ImageRequest.Builder(LocalContext.current)
                        .data(countryData.flag)//svg
                        .decoderFactory(SvgDecoder.Factory())
                        .size(coil.size.Size(150, 150))
                        .scale(coil.size.Scale.FIT)
                        .precision(Precision.EXACT)
                        .build()
                ),
                contentDescription = "Country's Flag",
                modifier = Modifier.fillMaxWidth()
            )
        }
        Column (modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally) {

            Text("${countryData.name}")
            Spacer(modifier = Modifier.size(8.dp))
            Text("${countryData.capital}")
        }
    }
}

