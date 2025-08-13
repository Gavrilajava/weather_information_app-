# Weather Information App

## Overview
The Weather Information App is a JavaFX-based application that provides real-time weather updates and forecasts. It features a modern, responsive interface with dynamic backgrounds that change based on the time of day.

## Features
- **Real-time Weather Updates**: Fetches current weather data from WeatherAPI.com
- **3-Day Forecast**: Shows detailed weather forecasts for the next three days
- **Dynamic Backgrounds**: Changes application background based on time of day (sunrise, day, sunset, night)
- **Unit Conversion**: Toggle between metric (°C, km/h) and imperial (°F, mph) units
- **Weather Icons**: Dynamic weather condition icons from WeatherAPI.com
- **Search History**: Tracks and displays recent weather searches
- **Error Handling**: Robust error handling for API failures and invalid inputs
- **Responsive Design**: Clean, modern interface with proper contrast and readability

## Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- WeatherAPI.com API key

## Getting Started
1. **Clone the Repository**: 
   ```bash
   git clone <repository-url>
   ```

2. **Navigate to the Project Directory**:
   ```bash
   cd WeatherInformationApp
   ```

3. **Set up the API Key**:
   ```bash
   export WEATHER_API_KEY=your-api-key-here
   ```

4. **Build and Run**:
   ```bash
   mvn clean compile
   mvn exec:java
   ```

## Project Structure
```
src/
├── main/
│   ├── java/
│   │   ├── api/
│   │   │   ├── ApiResponseParser.java    # Parses API JSON responses
│   │   │   └── WeatherApiClient.java     # Handles API communication
│   │   ├── gui/
│   │   │   ├── BackgroundManager.java    # Manages dynamic backgrounds
│   │   │   └── MainWindow.java           # Main application window
│   │   ├── models/
│   │   │   ├── ForecastData.java         # Forecast data model
│   │   │   ├── UnitSystem.java           # Unit system enumeration
│   │   │   └── WeatherData.java          # Current weather data model
│   │   ├── utils/
│   │   │   ├── ErrorHandler.java         # Centralized error handling
│   │   │   └── UnitConverter.java        # Unit conversion utilities
│   │   └── App.java                      # Application entry point
│   └── resources/
└── test/
    └── java/
        ├── api/
        │   └── ApiResponseParserTest.java # API parsing tests
        └── models/
            └── ForecastDataTest.java      # Data model tests
```

## Development
- Built with Java and JavaFX
- Uses Maven for dependency management
- Follows MVC architecture pattern
- Includes comprehensive unit tests
- Uses WeatherAPI.com for weather data

## Testing
Run the test suite:
```bash
mvn test
```

## Configuration
The application requires the following environment variable:
- `WEATHER_API_KEY`: Your WeatherAPI.com API key

## Contributing
1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License
This project is licensed under the MIT License - see the LICENSE file for details.