package models;

/**
 * Represents current weather conditions.
 * Contains temperature, humidity, wind speed, and weather condition information.
 */
public class WeatherData {
    private double temperature;   // Temperature in Celsius
    private double humidity;      // Humidity percentage (0-100)
    private double windSpeed;     // Wind speed in kilometers per hour
    private String condition;     // Text description of weather condition
    private String iconUrl;       // URL to weather condition icon

    /**
     * Creates a new WeatherData object with the specified weather information.
     *
     * @param temperature The temperature in Celsius
     * @param humidity The humidity percentage (0-100)
     * @param windSpeed The wind speed in kilometers per hour
     * @param condition Text description of the weather condition
     * @param iconUrl URL to the weather condition icon
     */
    public WeatherData(double temperature, double humidity, double windSpeed, 
                      String condition, String iconUrl) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.condition = condition;
        this.iconUrl = iconUrl;
    }

    /**
     * Gets the current temperature.
     * @return The temperature in Celsius
     */
    public double getTemperature() { return temperature; }

    /**
     * Gets the current humidity.
     * @return The humidity percentage (0-100)
     */
    public double getHumidity() { return humidity; }

    /**
     * Gets the current wind speed.
     * @return The wind speed in kilometers per hour
     */
    public double getWindSpeed() { return windSpeed; }

    /**
     * Gets the weather condition description.
     * @return Text description of the weather condition
     */
    public String getCondition() { return condition; }

    /**
     * Gets the URL for the weather condition icon.
     * @return Full URL to the weather condition icon
     */
    public String getIconUrl() { return iconUrl; }

    /**
     * Sets the temperature.
     * @param temperature The temperature in Celsius
     */
    public void setTemperature(double temperature) { this.temperature = temperature; }

    /**
     * Sets the humidity.
     * @param humidity The humidity percentage (0-100)
     */
    public void setHumidity(double humidity) { this.humidity = humidity; }

    /**
     * Sets the wind speed.
     * @param windSpeed The wind speed in kilometers per hour
     */
    public void setWindSpeed(double windSpeed) { this.windSpeed = windSpeed; }

    /**
     * Sets the weather condition description.
     * @param condition Text description of the weather condition
     */
    public void setCondition(String condition) { this.condition = condition; }

    /**
     * Sets the URL for the weather condition icon.
     * @param iconUrl Full URL to the weather condition icon
     */
    public void setIconUrl(String iconUrl) { this.iconUrl = iconUrl; }
}