package utils;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class UnitConverterTest {

    private static final double DELTA = 0.001; // Precision for floating-point comparisons

    @ParameterizedTest
    @CsvSource({
        "0.0, 32.0",    // Water freezing point
        "100.0, 212.0", // Water boiling point
        "-40.0, -40.0", // Intersection point
        "25.0, 77.0",   // Room temperature
        "37.0, 98.6"    // Body temperature
    })
    void celsiusToFahrenheit_ValidTemperatures_CorrectConversion(double celsius, double expectedFahrenheit) {
        assertEquals(expectedFahrenheit, UnitConverter.celsiusToFahrenheit(celsius), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
        "32.0, 0.0",    // Water freezing point
        "212.0, 100.0", // Water boiling point
        "-40.0, -40.0", // Intersection point
        "98.6, 37.0",   // Body temperature
        "77.0, 25.0"    // Room temperature
    })
    void fahrenheitToCelsius_ValidTemperatures_CorrectConversion(double fahrenheit, double expectedCelsius) {
        assertEquals(expectedCelsius, UnitConverter.fahrenheitToCelsius(fahrenheit), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
        "1.0, 0.621371",    // Base conversion
        "100.0, 62.1371",   // Highway speed
        "0.0, 0.0",         // Zero case
        "50.0, 31.06855"    // City speed
    })
    void kphToMph_ValidSpeeds_CorrectConversion(double kph, double expectedMph) {
        assertEquals(expectedMph, UnitConverter.kphToMph(kph), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
        "1.0, 1.609344",    // Base conversion
        "60.0, 96.56064",   // Highway speed
        "0.0, 0.0",         // Zero case
        "30.0, 48.28032"    // City speed
    })
    void mphToKph_ValidSpeeds_CorrectConversion(double mph, double expectedKph) {
        assertEquals(expectedKph, UnitConverter.mphToKph(mph), DELTA);
    }

    @Test
    void roundTripConversion_Temperature_MaintainsPrecision() {
        double originalTemp = 25.0;
        double converted = UnitConverter.fahrenheitToCelsius(
            UnitConverter.celsiusToFahrenheit(originalTemp)
        );
        assertEquals(originalTemp, converted, DELTA);
    }

    @Test
    void roundTripConversion_Speed_MaintainsPrecision() {
        double originalSpeed = 100.0;
        double converted = UnitConverter.mphToKph(
            UnitConverter.kphToMph(originalSpeed)
        );
        assertEquals(originalSpeed, converted, DELTA);
    }
}