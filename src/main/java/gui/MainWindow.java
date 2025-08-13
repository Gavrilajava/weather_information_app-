package gui;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.util.Duration;
import api.WeatherApiClient;
import models.WeatherData;
import models.ForecastData;
import models.UnitSystem;
import utils.ErrorHandler;
import utils.UnitConverter;

import java.util.List;

public class MainWindow {
    private TextField locationInput;
    private Button fetchWeatherButton;
    private Label weatherInfoLabel;
    private ListView<String> historyListView;
    private VBox content;
    private WeatherApiClient weatherClient;
    private ImageView weatherIcon;
    private VBox forecastBox;
    private ToggleGroup unitToggle;
    private UnitSystem currentUnit = UnitSystem.METRIC;

    /**
     * Creates a new MainWindow with the specified WeatherAPI key.
     * Initializes all UI components and sets up event handlers.
     * 
     * @param apiKey The WeatherAPI.com API key
     */
    public MainWindow(String apiKey) {
        this.weatherClient = new WeatherApiClient(apiKey);
        initializeComponents();
    }

    /**
     * Initializes and configures all UI components.
     * Sets up the layout, styling, and event handlers.
     * Configures dynamic background updates and unit conversion controls.
     */
    private void initializeComponents() {
        locationInput = new TextField();
        locationInput.setPromptText("Enter city name or coordinates");

        fetchWeatherButton = new Button("Get Weather");
        fetchWeatherButton.setOnAction(e -> fetchWeather());

        weatherInfoLabel = new Label("Weather information will be displayed here.");

        weatherIcon = new ImageView();
        weatherIcon.setFitHeight(50);
        weatherIcon.setFitWidth(50);

        HBox weatherBox = new HBox(10, weatherIcon, weatherInfoLabel);

        historyListView = new ListView<>();

        forecastBox = new VBox(10);
        forecastBox.setStyle("-fx-padding: 10; -fx-border-color: #cccccc; -fx-border-radius: 5;");

        // Create unit toggle buttons
        unitToggle = new ToggleGroup();
        RadioButton metricButton = new RadioButton("Metric (°C, km/h)");
        RadioButton imperialButton = new RadioButton("Imperial (°F, mph)");
        metricButton.setToggleGroup(unitToggle);
        imperialButton.setToggleGroup(unitToggle);
        metricButton.setSelected(true);

        HBox unitBox = new HBox(10, metricButton, imperialButton);
        unitBox.setAlignment(Pos.CENTER);

        // Add unit change listener
        unitToggle.selectedToggleProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal == metricButton) {
                currentUnit = UnitSystem.METRIC;
            } else {
                currentUnit = UnitSystem.IMPERIAL;
            }
            refreshDisplay();
        });

        content = new VBox(10, locationInput, fetchWeatherButton, unitBox,
                          weatherBox, forecastBox, new Label("Search History:"),
                          historyListView);
        content.setPadding(new Insets(20));
        
        // Add dynamic background
        updateBackground();
        
        // Update background every minute
        Timeline backgroundUpdater = new Timeline(
            new KeyFrame(Duration.minutes(1), e -> updateBackground())
        );
        backgroundUpdater.setCycleCount(Timeline.INDEFINITE);
        backgroundUpdater.play();

        // Style text elements for better contrast
        String labelStyle = "-fx-text-fill: white; -fx-font-weight: bold; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 2, 0, 0, 1);";
        
        weatherInfoLabel.setStyle(labelStyle);
        weatherInfoLabel.setWrapText(true);
        
        forecastBox.setStyle("-fx-padding: 10; -fx-border-color: rgba(255,255,255,0.3); -fx-border-radius: 5;");
        
        metricButton.setStyle("-fx-text-fill: white;");
        imperialButton.setStyle("-fx-text-fill: white;");

        // Add semi-transparent background to ListView
        historyListView.setStyle("-fx-control-inner-background: rgba(255,255,255,0.1); -fx-text-fill: white;");

        // Style all labels in the application
        content.lookupAll("Label").forEach(node -> {
            Label label = (Label) node;
            label.setStyle(labelStyle);
        });
    }

    /**
     * Updates the background gradient based on current time of day.
     * Called initially and every minute thereafter.
     */
    private void updateBackground() {
        content.setBackground(BackgroundManager.getTimeBasedBackground());
    }

    /**
     * Returns the main content region of the window.
     * Used by the application to add the UI to the scene.
     * 
     * @return Region containing all UI components
     */
    public Region getContent() {
        return content;
    }

    /**
     * Fetches and displays weather data for the entered location.
     * Retrieves both current conditions and 3-day forecast.
     * Updates the history list with successful searches.
     */
    private void fetchWeather() {
        String location = locationInput.getText().trim();
        
        if (location.isEmpty()) {
            ErrorHandler.handleInvalidLocation();
            return;
        }
        
        try {
            WeatherData weather = weatherClient.getWeatherData(location);
            updateCurrentWeather(weather);
            
            List<ForecastData> forecast = weatherClient.getForecast(location, 3);
            updateForecast(forecast);
            
            // Add to history only if successful
            if (!historyListView.getItems().contains(location)) {
                historyListView.getItems().add(0, location);
            }
        } catch (IllegalArgumentException e) {
            ErrorHandler.handleInvalidLocation();
            clearWeatherDisplay();
        } catch (Exception e) {
            ErrorHandler.handleApiError();
            clearWeatherDisplay();
        }
    }

    private void clearWeatherDisplay() {
        weatherInfoLabel.setText("");
        forecastBox.getChildren().clear();
        weatherIcon.setImage(null);
    }

    /**
     * Updates the current weather display with new data.
     * Formats temperature and wind speed according to selected unit system.
     * 
     * @param weather Current weather data to display
     */
    private void updateCurrentWeather(WeatherData weather) {
        String temperature = formatTemperature(weather.getTemperature());
        String windSpeed = formatWindSpeed(weather.getWindSpeed());

        String weatherInfo = String.format(
                "Temperature: %s\nHumidity: %.1f%%\nWind Speed: %s\nCondition: %s",
                temperature,
                weather.getHumidity(),
                windSpeed,
                weather.getCondition()
        );
        weatherInfoLabel.setText(weatherInfo);

        Image icon = new Image(weather.getIconUrl());
        weatherIcon.setImage(icon);
    }

    /**
     * Updates the forecast section with new data.
     * Displays a 3-day forecast with icons and formatted temperatures.
     * 
     * @param forecast List of forecast data for upcoming days
     */
    private void updateForecast(List<ForecastData> forecast) {
        forecastBox.getChildren().clear();
        Label titleLabel = new Label("3-Day Forecast");
        titleLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14;");
        forecastBox.getChildren().add(titleLabel);

        String labelStyle = "-fx-text-fill: white; -fx-font-weight: bold; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.8), 2, 0, 0, 1);";
        titleLabel.setStyle(labelStyle);

        for (ForecastData day : forecast) {
            HBox dayBox = new HBox(10);
            dayBox.setAlignment(Pos.CENTER_LEFT);

            ImageView dayIcon = new ImageView(new Image(day.getIconUrl()));
            dayIcon.setFitHeight(30);
            dayIcon.setFitWidth(30);

            String temperature = formatTemperature(day.getTemperature());

            Label dateLabel = new Label(day.getDate());
            Label tempLabel = new Label(temperature);
            Label condLabel = new Label(day.getCondition());

            dateLabel.setStyle(labelStyle);
            tempLabel.setStyle(labelStyle);
            condLabel.setStyle(labelStyle);

            dayBox.getChildren().addAll(dateLabel, dayIcon, tempLabel, condLabel);
            forecastBox.getChildren().add(dayBox);
        }
    }

    /**
     * Formats temperature values according to current unit system.
     * 
     * @param tempCelsius Temperature in Celsius
     * @return Formatted string with appropriate unit symbol
     */
    private String formatTemperature(double tempCelsius) {
        if (currentUnit == UnitSystem.IMPERIAL) {
            return String.format("%.1f°F", UnitConverter.celsiusToFahrenheit(tempCelsius));
        }
        return String.format("%.1f°C", tempCelsius);
    }

    /**
     * Formats wind speed values according to current unit system.
     * 
     * @param speedKph Wind speed in kilometers per hour
     * @return Formatted string with appropriate unit
     */
    private String formatWindSpeed(double speedKph) {
        if (currentUnit == UnitSystem.IMPERIAL) {
            return String.format("%.1f mph", UnitConverter.kphToMph(speedKph));
        }
        return String.format("%.1f km/h", speedKph);
    }

    /**
     * Refreshes the weather display using current location and unit settings.
     * Called when unit system is changed to update displayed values.
     */
    private void refreshDisplay() {
        String location = locationInput.getText();
        if (!location.isEmpty()) {
            try {
                WeatherData weatherData = weatherClient.getWeatherData(location);
                List<ForecastData> forecast = weatherClient.getForecast(location, 3);
                updateCurrentWeather(weatherData);
                updateForecast(forecast);
            } catch (Exception e) {
                ErrorHandler.handleApiError();
            }
        }
    }
}