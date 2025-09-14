package com.example.countryapp


import com.google.gson.annotations.SerializedName

data class Data(
    @SerializedName("name")
    val name: String, // Kazakhstan
    @SerializedName("capital")
    val capital: String, // Astana
    @SerializedName("region")
    val region: String, // Asia
    @SerializedName("subregion")
    val subregion: String, // Central Asia
    @SerializedName("population")
    val population: Int, // 18360000
    @SerializedName("area")
    val area: Double, // 2724900
    @SerializedName("coordinates")
    val coordinates: Coordinates,
    @SerializedName("borders")
    val borders: List<String>,
    @SerializedName("timezones")
    val timezones: List<String>,
    @SerializedName("currency")
    val currency: String, // Tenge (KZT)
    @SerializedName("languages")
    val languages: List<String>,
    @SerializedName("flag")
    val flag: String // https://flagcdn.com/kz.svg
)