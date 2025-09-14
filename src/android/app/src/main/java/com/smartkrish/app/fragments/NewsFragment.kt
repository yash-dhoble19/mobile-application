package com.smartkrish.app.fragments

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.app.ActivityCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.smartkrish.app.R
import com.smartkrish.app.adapters.NewsAdapter
import com.smartkrish.app.models.NewsItem
import com.smartkrish.app.models.WeatherInfo

class NewsFragment : Fragment() {
    
    private lateinit var weatherCard: View
    private lateinit var weatherLocation: TextView
    private lateinit var weatherTemp: TextView
    private lateinit var weatherDescription: TextView
    private lateinit var weatherHumidity: TextView
    private lateinit var weatherWindSpeed: TextView
    private lateinit var newsRecyclerView: RecyclerView
    
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_news, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupViews(view)
        setupLocation()
        setupNewsRecyclerView(view)
        loadWeatherData()
    }
    
    private fun setupViews(view: View) {
        weatherCard = view.findViewById(R.id.weather_card)
        weatherLocation = view.findViewById(R.id.weather_location)
        weatherTemp = view.findViewById(R.id.weather_temp)
        weatherDescription = view.findViewById(R.id.weather_description)
        weatherHumidity = view.findViewById(R.id.weather_humidity)
        weatherWindSpeed = view.findViewById(R.id.weather_wind_speed)
    }
    
    private fun setupLocation() {
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())
    }
    
    private fun setupNewsRecyclerView(view: View) {
        newsRecyclerView = view.findViewById(R.id.news_recyclerview)
        
        val newsItems = listOf(
            NewsItem(
                "Government Announces New Crop Insurance Scheme",
                "The government has announced a new comprehensive crop insurance scheme to protect farmers against natural calamities.",
                "2 hours ago",
                "Agriculture Ministry"
            ),
            NewsItem(
                "Monsoon Forecast: Above Normal Rainfall Expected",
                "IMD predicts above normal rainfall for this monsoon season, beneficial for kharif crops.",
                "4 hours ago",
                "Weather Department"
            ),
            NewsItem(
                "New Organic Farming Guidelines Released",
                "Government releases new guidelines for organic farming certification and subsidies.",
                "6 hours ago",
                "Agriculture Ministry"
            ),
            NewsItem(
                "Commodity Prices Show Upward Trend",
                "Major crop prices including wheat and rice show upward trend in national markets.",
                "8 hours ago",
                "Market News"
            ),
            NewsItem(
                "Digital Agriculture Platform Launched",
                "New digital platform launched to connect farmers directly with buyers and eliminate middlemen.",
                "12 hours ago",
                "Technology News"
            ),
            NewsItem(
                "Fertilizer Subsidy Increase Announced",
                "Government announces increase in fertilizer subsidy to support farmers during current season.",
                "1 day ago",
                "Policy News"
            )
        )
        
        val adapter = NewsAdapter(newsItems) { newsItem ->
            handleNewsItemClick(newsItem)
        }
        
        newsRecyclerView.layoutManager = LinearLayoutManager(context)
        newsRecyclerView.adapter = adapter
    }
    
    private fun loadWeatherData() {
        // Check location permission
        if (ActivityCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            getCurrentLocationAndWeather()
        } else {
            // Request permission or show default weather
            showDefaultWeather()
        }
    }
    
    private fun getCurrentLocationAndWeather() {
        if (ActivityCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
                location?.let {
                    // In a real app, you would make an API call to get weather data
                    // For now, we'll show mock data
                    showWeatherData(
                        WeatherInfo(
                            location = "Current Location",
                            temperature = "28°C",
                            description = "Partly Cloudy",
                            humidity = "65%",
                            windSpeed = "12 km/h"
                        )
                    )
                } ?: showDefaultWeather()
            }
        }
    }
    
    private fun showDefaultWeather() {
        showWeatherData(
            WeatherInfo(
                location = "Delhi, India",
                temperature = "32°C",
                description = "Clear Sky",
                humidity = "60%",
                windSpeed = "8 km/h"
            )
        )
    }
    
    private fun showWeatherData(weather: WeatherInfo) {
        weatherLocation.text = weather.location
        weatherTemp.text = weather.temperature
        weatherDescription.text = weather.description
        weatherHumidity.text = "Humidity: ${weather.humidity}"
        weatherWindSpeed.text = "Wind: ${weather.windSpeed}"
    }
    
    private fun handleNewsItemClick(newsItem: NewsItem) {
        // Handle news item click - show full article, etc.
    }
}