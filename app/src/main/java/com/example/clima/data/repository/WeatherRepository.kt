package com.example.clima.data.repository

import com.example.clima.data.api.WeatherService
import com.example.clima.data.model.WeatherResponse
import javax.inject.Inject

class WeatherRepository @Inject constructor(
    private val api: WeatherService
) {
    suspend fun getWeather(city: String, apiKey: String): WeatherResponse {
        return api.getCurrentWeather(city, apiKey)
    }
}
