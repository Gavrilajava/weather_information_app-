package api;

import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import models.WeatherData;
import models.ForecastData;
import org.json.JSONObject;

/**
 * Client for interacting with the WeatherAPI.com REST API.
 * Handles HTTP requests and response parsing for weather data.
 */
public class WeatherApiClient {
    private final String apiKey;
    private final CloseableHttpClient httpClient;
    private static final String BASE_URL = "https://api.weatherapi.com/v1/current.json";
    private static final String FORECAST_URL = "https://api.weatherapi.com/v1/forecast.json";

    /**
     * Creates a new WeatherApiClient with default HTTP client.
     * 
     * @param apiKey The WeatherAPI.com API key
     * @throws IllegalArgumentException if apiKey is null or empty
     */
    public WeatherApiClient(String apiKey) {
        this(apiKey, HttpClients.createDefault());
    }

    /**
     * Creates a new WeatherApiClient with custom HTTP client.
     * Primarily used for testing with mock HTTP clients.
     * 
     * @param apiKey The WeatherAPI.com API key
     * @param httpClient Custom HTTP client for making requests
     * @throws IllegalArgumentException if apiKey is null or empty
     */
    public WeatherApiClient(String apiKey, CloseableHttpClient httpClient) {
        if (apiKey == null || apiKey.trim().isEmpty()) {
            throw new IllegalArgumentException("API key cannot be null or empty");
        }
        this.apiKey = apiKey;
        this.httpClient = httpClient;
    }

    /**
     * Fetches current weather data for a specified location.
     * 
     * @param location Name of city or coordinates (e.g., "London" or "51.5074,-0.1278")
     * @return WeatherData object containing current weather information
     * @throws IllegalArgumentException if location is invalid
     * @throws Exception if API request fails or response parsing fails
     */
    public WeatherData getWeatherData(String location) throws Exception {
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("Location cannot be empty");
        }

        String encodedLocation = URLEncoder.encode(location.trim(), StandardCharsets.UTF_8);
        String url = String.format("%s?key=%s&q=%s", BASE_URL, apiKey, encodedLocation);
        
        try {
            HttpGet request = new HttpGet(url);
            String response = EntityUtils.toString(httpClient.execute(request).getEntity());
            
            // Check for API error response
            JSONObject jsonResponse = new JSONObject(response);
            if (jsonResponse.has("error")) {
                JSONObject error = jsonResponse.getJSONObject("error");
                int code = error.getInt("code");
                // Code 1006 is "Location not found"
                if (code == 1006) {
                    throw new IllegalArgumentException("Location not found: " + location);
                }
                throw new Exception(error.getString("message"));
            }
            
            return new ApiResponseParser().parseWeatherData(response);
        } catch (IllegalArgumentException e) {
            throw e;  // Re-throw location errors
        } catch (Exception e) {
            throw new Exception("Failed to fetch weather data: " + e.getMessage());
        }
    }

    /**
     * Fetches weather forecast for a specified location and number of days.
     * 
     * @param location Name of city or coordinates
     * @param days Number of days to forecast (1-3)
     * @return List of ForecastData objects, one for each day
     * @throws IllegalArgumentException if location is invalid or days is out of range
     * @throws Exception if API request fails or response parsing fails
     */
    public List<ForecastData> getForecast(String location, int days) throws Exception {
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid location");
        }
        if (days < 1 || days > 3) {
            throw new IllegalArgumentException("Days must be between 1 and 3");
        }

        String encodedLocation = URLEncoder.encode(location.trim(), StandardCharsets.UTF_8.toString());
        String url = String.format("%s?key=%s&q=%s&days=%d&aqi=no", FORECAST_URL, apiKey, encodedLocation, days);
        
        try {
            HttpGet request = new HttpGet(url);
            String response = EntityUtils.toString(httpClient.execute(request).getEntity());
            return new ApiResponseParser().parseForecastData(response);
        } catch (Exception e) {
            throw new Exception("Failed to fetch forecast data: " + e.getMessage());
        }
    }
}