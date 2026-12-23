package app.metcast.weather.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import app.metcast.weather.data.CityRepository
import app.metcast.weather.data.WeatherRepository

/**
 * Фабрика ViewModel, чтобы передать в WeatherViewModel наши репозитории.
 * Используется в MainActivity при создании ViewModel через делегат by viewModels().
 */
class WeatherViewModelFactory(
    private val cityRepository: CityRepository,
    private val weatherRepository: WeatherRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(WeatherViewModel::class.java)) {
            return WeatherViewModel(
                cityRepository = cityRepository,
                weatherRepository = weatherRepository
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
