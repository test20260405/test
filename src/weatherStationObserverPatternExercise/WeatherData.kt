package observer.weatherStationObserverPatternExercise

open class WeatherData : Subject {
    private val observers = ArrayList<Observer>()
    private var temperature: Float = 0f

    var humidity: Float = 0f
        private set

    var pressure: Float = 0f
        private set
    private val changed = false

    fun getTemperature() = temperature

    override fun registerObserver(o: Observer) {
        observers.add(o)
    }

    override fun removeObserver(o: Observer) {
        val i = observers.indexOf(o)
        if (i >= 0) {
            observers.removeAt(i)
        }
    }

    override fun notifyObservers() {
        for (observer in observers) {
            //observer.update(temperature, humidity, pressure)
            observer.update()
        }
    }

    fun measurementsChanged() {
        notifyObservers()
    }


    open fun setMeasurements(temperature: Float, humidity: Float, pressure: Float) {
        this.temperature = temperature
        this.humidity = humidity
        this.pressure = pressure
        measurementsChanged()
    }
}
