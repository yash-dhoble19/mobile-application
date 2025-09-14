package com.smartkrish.app.models

data class WeatherInfo(
    val location: String,
    val temperature: String,
    val description: String,
    val humidity: String,
    val windSpeed: String
)