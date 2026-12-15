import java.util.Observable;
import java.util.Observer;

// Concrete Observer implementing java.util.Observer
@SuppressWarnings("deprecation")
class CurrentConditionsDisplay implements Observer, DisplayElement {
    private float temperature;
    private float humidity;
    private float pressure;

    public CurrentConditionsDisplay(Observable observable) {
        observable.addObserver(this);
    }

    @Override
    public void update(Observable obs, Object arg) {
        if (obs instanceof WeatherData) {
            WeatherData weatherData = (WeatherData) obs;
            this.temperature = weatherData.getTemperature();
            this.humidity = weatherData.getHumidity();
            this.pressure = weatherData.getPressure();
            display();
        }
    }

    @Override
    public void display() {
        System.out.println("Current conditions: " + temperature + "C, "
                + humidity + "% humidity, " + pressure + " hPa pressure");
    }
}

// Display interface for Observer display elements
interface DisplayElement {
    void display();
}

// Subject (Observable) using Java's built-in java.util.Observable
@SuppressWarnings("deprecation")
class WeatherData extends Observable {
    private float temperature;
    private float humidity;
    private float pressure;

    public WeatherData() {
    }

    public void mesurmentsChanged() {
        setChanged();
        notifyObservers();
    }

    public void setMesurment(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        mesurmentsChanged();
    }

    public float getTemperature() {
        return temperature;
    }

    public float getHumidity() {
        return humidity;
    }

    public float getPressure() {
        return pressure;
    }
}

// Client / Demo class for built-in java.util.Observable Weather Station
public class WeatherStation {
    public static void main(String[] args) {
        WeatherData weatherData = new WeatherData();
        new CurrentConditionsDisplay(weatherData);

        System.out.println("=== Weather Station Updates (java.util.Observable) ===");
        weatherData.setMesurment(28.5f, 65.0f, 1012.3f);
        weatherData.setMesurment(30.2f, 70.0f, 1009.8f);
        weatherData.setMesurment(26.0f, 82.0f, 1005.4f);
    }
}
