package api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import models.WeatherData;
import models.ForecastData;
import java.util.List;

public class ApiResponseParserTest {
    
    private ApiResponseParser parser;
    
    @BeforeEach
    void setUp() {
        parser = new ApiResponseParser();
    }

    @Test
    void parseWeatherData_ValidJson_ReturnsWeatherData() {
        // Arrange
        String jsonResponse = """
            {
                "current": {
                    "temp_c": 20.5,
                    "humidity": 65,
                    "wind_kph": 5.5,
                    "condition": {
                        "text": "Sunny",
                        "icon": "//cdn.weatherapi.com/weather/64x64/day/113.png"
                    }
                }
            }
            """;

        // Act
        WeatherData result = parser.parseWeatherData(jsonResponse);

        // Assert
        assertNotNull(result);
        assertEquals(20.5, result.getTemperature(), 0.01);
        assertEquals(65.0, result.getHumidity(), 0.01);
        assertEquals(5.5, result.getWindSpeed(), 0.01);
        assertEquals("Sunny", result.getCondition());
        assertEquals("https://cdn.weatherapi.com/weather/64x64/day/113.png", result.getIconUrl());
    }

    @Test
    void parseWeatherData_InvalidJson_ThrowsException() {
        // Arrange
        String invalidJson = "{ invalid json }";

        // Act & Assert
        assertThrows(org.json.JSONException.class, () -> {
            parser.parseWeatherData(invalidJson);
        });
    }

    @Test
    void parseForecastData_ValidJson_ReturnsForecastList() {
        // Arrange
        String jsonResponse = """
            {
                "forecast": {
                    "forecastday": [
                        {
                            "date": "2025-08-13",
                            "day": {
                                "avgtemp_c": 22.5,
                                "condition": {
                                    "text": "Partly cloudy",
                                    "icon": "//cdn.weatherapi.com/weather/64x64/day/116.png"
                                }
                            }
                        }
                    ]
                }
            }
            """;

        // Act
        List<ForecastData> result = parser.parseForecastData(jsonResponse);

        // Assert
        assertNotNull(result);
        assertFalse(result.isEmpty());
        ForecastData forecast = result.get(0);
        assertEquals("2025-08-13", forecast.getDate());
        assertEquals(22.5, forecast.getTemperature(), 0.01);
        assertEquals("Partly cloudy", forecast.getCondition());
        assertEquals("https://cdn.weatherapi.com/weather/64x64/day/116.png", forecast.getIconUrl());
    }

    @Test
    void parseForecastData_InvalidJson_ThrowsException() {
        // Arrange
        String invalidJson = "{ invalid json }";

        // Act & Assert
        assertThrows(org.json.JSONException.class, () -> {
            parser.parseForecastData(invalidJson);
        });
    }
}