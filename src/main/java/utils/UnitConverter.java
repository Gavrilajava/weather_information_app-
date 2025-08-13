package utils;

/**
 * Utility class for converting between different measurement units.
 * Provides methods for temperature and wind speed conversions.
 */
public class UnitConverter {

    /**
     * Converts temperature from Celsius to Fahrenheit.
     * Formula: °F = (°C × 9/5) + 32
     *
     * @param celsius Temperature in Celsius
     * @return Temperature in Fahrenheit
     */
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9/5) + 32;
    }

    /**
     * Converts temperature from Fahrenheit to Celsius.
     * Formula: °C = (°F - 32) × 5/9
     *
     * @param fahrenheit Temperature in Fahrenheit
     * @return Temperature in Celsius
     */
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5/9;
    }

    /**
     * Converts wind speed from kilometers per hour to miles per hour.
     * Uses the standard conversion factor of 0.621371.
     *
     * @param kph Wind speed in kilometers per hour
     * @return Wind speed in miles per hour
     */
    public static double kphToMph(double kph) {
        return kph * 0.621371;
    }

    /**
     * Converts wind speed from miles per hour to kilometers per hour.
     * Uses the standard conversion factor of 0.621371.
     *
     * @param mph Wind speed in miles per hour
     * @return Wind speed in kilometers per hour
     */
    public static double mphToKph(double mph) {
        return mph / 0.621371;
    }
}