package models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WeatherDataTest {
    
    private static final String TEST_ICON_URL = "https://example.com/weather/sunny.png";

    @Test
    public void testConstructorAndGetters() {
        WeatherData weatherData = new WeatherData(25.0, 65.0, 10.0, "Sunny", TEST_ICON_URL);
        
        assertEquals(25.0, weatherData.getTemperature(), 0.01);
        assertEquals(65.0, weatherData.getHumidity(), 0.01);
        assertEquals(10.0, weatherData.getWindSpeed(), 0.01);
        assertEquals("Sunny", weatherData.getCondition());
        assertEquals(TEST_ICON_URL, weatherData.getIconUrl());
    }

    @Test
    public void testSetters() {
        WeatherData weatherData = new WeatherData(20.0, 60.0, 5.0, "Clear", TEST_ICON_URL);
        
        weatherData.setTemperature(22.0);
        weatherData.setHumidity(70.0);
        weatherData.setWindSpeed(7.0);
        weatherData.setCondition("Cloudy");
        weatherData.setIconUrl("https://example.com/weather/cloudy.png");
        
        assertEquals(22.0, weatherData.getTemperature(), 0.01);
        assertEquals(70.0, weatherData.getHumidity(), 0.01);
        assertEquals(7.0, weatherData.getWindSpeed(), 0.01);
        assertEquals("Cloudy", weatherData.getCondition());
        assertEquals("https://example.com/weather/cloudy.png", weatherData.getIconUrl());
    }
}