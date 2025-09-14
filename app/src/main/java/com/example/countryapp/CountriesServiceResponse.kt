package com.example.countryapp

import com.google.gson.annotations.SerializedName

data class CountriesServiceResponse(
    @SerializedName("message")
    val message: String, // Successfully retrieved data for 'kazakhstan'
    @SerializedName("data")
    val `data`: List<Data>,
    @SerializedName("statusCode")
    val statusCode: Int // 200
)