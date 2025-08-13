package models;

/**
 * Represents weather forecast data for a single day.
 * Contains date, temperature, weather condition, and condition icon information.
 */
public class ForecastData {
    private String date;          // Date in YYYY-MM-DD format
    private double temperature;   // Temperature in Celsius
    private String condition;     // Text description of weather condition
    private String iconUrl;       // URL to weather condition icon

    /**
     * Creates a new ForecastData object with the specified weather information.
     *
     * @param date The forecast date in YYYY-MM-DD format
     * @param temperature The temperature in Celsius
     * @param condition Text description of the weather condition
     * @param iconUrl URL to the weather condition icon
     */
    public ForecastData(String date, double temperature, String condition, String iconUrl) {
        this.date = date;
        this.temperature = temperature;
        this.condition = condition;
        this.iconUrl = iconUrl;
    }

    /**
     * Gets the forecast date.
     * @return The date in YYYY-MM-DD format
     */
    public String getDate() { return date; }

    /**
     * Gets the temperature.
     * @return The temperature in Celsius
     */
    public double getTemperature() { return temperature; }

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
     * Sets the forecast date.
     * @param date The date in YYYY-MM-DD format
     */
    public void setDate(String date) { this.date = date; }

    /**
     * Sets the temperature.
     * @param temperature The temperature in Celsius
     */
    public void setTemperature(double temperature) { this.temperature = temperature; }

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