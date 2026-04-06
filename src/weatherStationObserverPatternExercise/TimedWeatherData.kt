package weatherStationObserverPatternExercise

import observer.weatherStationObserverPatternExercise.WeatherData
import java.util.*

class TimedWeatherData : WeatherData() {
    private var measuredTime: String = ""

    override fun setMeasurements(temp: Float, hum: Float, pres: Float) {
        measuredTime = Date().toString()
        super.setMeasurements(temp, hum, pres)
    }

    fun getMeasuredTime() = measuredTime
}