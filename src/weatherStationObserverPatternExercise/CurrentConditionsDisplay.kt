package observer.weatherStationObserverPatternExercise

import weatherStationObserverPatternExercise.TimedWeatherData

class CurrentConditionsDisplay(private val weatherData: Subject) : Observer, DisplayElement {
    private var temperature = 0f
    private var humidity = 0f
    private var measuredTime = ""

    init {
        weatherData.registerObserver(this)
    }

//    override fun update(temperature: Float, humidity: Float, pressure: Float) {
//        this.temperature = temperature
//        this.humidity = humidity
//        display()
//    }

    override fun display() {
        println("[Time: $measuredTime] Current conditions: $temperature F degrees and $humidity% humidity")

    }

    override fun update() {

        if (weatherData is TimedWeatherData) {
            this.temperature = weatherData.getTemperature()
            this.humidity = weatherData.humidity
            this.measuredTime = weatherData.getMeasuredTime()
            display()
        }
    }
}
