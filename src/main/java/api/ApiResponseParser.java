package api;

import org.json.JSONArray;
import org.json.JSONObject;
import models.WeatherData;
import models.ForecastData;

import java.util.ArrayList;
import java.util.List;

/**
 * Parser for WeatherAPI.com JSON responses.
 * Converts JSON weather data into application model objects.
 */
public class ApiResponseParser {

    /**
     * Parses current weather data from WeatherAPI.com JSON response.
     * 
     * @param jsonResponse Raw JSON string from the API
     * @return WeatherData object containing parsed weather information
     * @throws org.json.JSONException if JSON is malformed or missing required fields
     */
    public WeatherData parseWeatherData(String jsonResponse) {
        // Parse the root JSON object and navigate to required nodes
        JSONObject jsonObject = new JSONObject(jsonResponse);
        JSONObject current = jsonObject.getJSONObject("current");
        JSONObject condition = current.getJSONObject("condition");

        // Extract weather data from JSON
        double temperature = current.getDouble("temp_c");
        double humidity = current.getDouble("humidity");
        double windSpeed = current.getDouble("wind_kph");
        String weatherCondition = condition.getString("text");
        // WeatherAPI.com provides relative URLs, so we add https: prefix
        String iconUrl = "https:" + condition.getString("icon");

        return new WeatherData(temperature, humidity, windSpeed, weatherCondition, iconUrl);
    }

    /**
     * Parses forecast data from WeatherAPI.com JSON response.
     * 
     * @param jsonResponse Raw JSON string from the API
     * @return List of ForecastData objects, one for each day in the forecast
     * @throws org.json.JSONException if JSON is malformed or missing required fields
     */
    public List<ForecastData> parseForecastData(String jsonResponse) {
        // Parse the root JSON object and navigate to forecast array
        JSONObject jsonObject = new JSONObject(jsonResponse);
        JSONObject forecast = jsonObject.getJSONObject("forecast");
        JSONArray forecastDays = forecast.getJSONArray("forecastday");

        // Create list to store forecast data
        List<ForecastData> forecasts = new ArrayList<>();
        
        // Iterate through each day in the forecast
        for (int i = 0; i < forecastDays.length(); i++) {
            JSONObject day = forecastDays.getJSONObject(i);
            JSONObject dayData = day.getJSONObject("day");
            JSONObject condition = dayData.getJSONObject("condition");

            // Extract daily forecast data
            String date = day.getString("date");
            double temperature = dayData.getDouble("avgtemp_c");
            String weatherCondition = condition.getString("text");
            // WeatherAPI.com provides relative URLs, so we add https: prefix
            String iconUrl = "https:" + condition.getString("icon");

            forecasts.add(new ForecastData(date, temperature, weatherCondition, iconUrl));
        }
        return forecasts;
    }
}