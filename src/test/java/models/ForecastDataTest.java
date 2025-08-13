package models;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class ForecastDataTest {
    
    private ForecastData forecastData;
    private static final String TEST_DATE = "2025-08-12";
    private static final double TEST_TEMP = 25.5;
    private static final String TEST_CONDITION = "Sunny";
    private static final String TEST_ICON_URL = "https://example.com/weather/sunny.png";

    @BeforeEach
    void setUp() {
        forecastData = new ForecastData(TEST_DATE, TEST_TEMP, TEST_CONDITION, TEST_ICON_URL);
    }

    @Test
    void constructor_SetsInitialValues() {
        assertEquals(TEST_DATE, forecastData.getDate());
        assertEquals(TEST_TEMP, forecastData.getTemperature(), 0.01);
        assertEquals(TEST_CONDITION, forecastData.getCondition());
        assertEquals(TEST_ICON_URL, forecastData.getIconUrl());
    }

    @Test
    void setDate_ChangesDate() {
        String newDate = "2025-08-13";
        forecastData.setDate(newDate);
        assertEquals(newDate, forecastData.getDate());
    }

    @Test
    void setTemperature_ChangesTemperature() {
        double newTemp = 30.0;
        forecastData.setTemperature(newTemp);
        assertEquals(newTemp, forecastData.getTemperature(), 0.01);
    }

    @Test
    void setCondition_ChangesCondition() {
        String newCondition = "Cloudy";
        forecastData.setCondition(newCondition);
        assertEquals(newCondition, forecastData.getCondition());
    }

    @Test
    void testConstructorAndGetters() {
        ForecastData forecastData = new ForecastData(
            "2025-08-13", 
            25.0, 
            "Sunny",
            TEST_ICON_URL
        );
        
        assertEquals("2025-08-13", forecastData.getDate());
        assertEquals(25.0, forecastData.getTemperature(), 0.01);
        assertEquals("Sunny", forecastData.getCondition());
        assertEquals(TEST_ICON_URL, forecastData.getIconUrl());
    }
}