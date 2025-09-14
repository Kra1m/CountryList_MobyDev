package com.example.countryapp


import com.google.gson.annotations.SerializedName

data class CountryServiceResponse(
    @SerializedName("message")
    val message: String, // Successfully retrieved data for 'kazakhstan'
    @SerializedName("data")
    val `data`: Data,
    @SerializedName("statusCode")
    val statusCode: Int // 200
)