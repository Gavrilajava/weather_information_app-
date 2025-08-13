package api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.impl.client.CloseableHttpClient;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import models.WeatherData;

@ExtendWith(MockitoExtension.class)
class WeatherApiClientTest {
    
    @Mock
    private CloseableHttpClient mockHttpClient;
    @Mock
    private CloseableHttpResponse mockResponse;
    @Mock
    private HttpEntity mockEntity;

    @Test
    void testGetWeatherData_Success() throws Exception {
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
        InputStream inputStream = new ByteArrayInputStream(jsonResponse.getBytes());
        
        when(mockHttpClient.execute(any())).thenReturn(mockResponse);
        when(mockResponse.getEntity()).thenReturn(mockEntity);
        when(mockEntity.getContent()).thenReturn(inputStream);

        WeatherApiClient client = new WeatherApiClient("test-api-key", mockHttpClient);

        // Act
        WeatherData result = client.getWeatherData("London");

        // Assert
        assertNotNull(result);
        assertEquals(20.5, result.getTemperature(), 0.01);
        assertEquals(65.0, result.getHumidity(), 0.01);
        assertEquals(5.5, result.getWindSpeed(), 0.01);
        assertEquals("Sunny", result.getCondition());
        assertEquals("https://cdn.weatherapi.com/weather/64x64/day/113.png", result.getIconUrl());
    }

    @Test
    void testGetWeatherData_InvalidLocation() {
        WeatherApiClient client = new WeatherApiClient("test-api-key", mockHttpClient);
        
        assertThrows(IllegalArgumentException.class, () -> {
            client.getWeatherData("");
        });
    }
}