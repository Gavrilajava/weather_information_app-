package models;

/**
 * Represents measurement unit systems used in the weather application.
 * Provides unit symbols for temperature and wind speed for each system.
 */
public enum UnitSystem {
    /** Metric system using Celsius and kilometers per hour */
    METRIC("°C", "km/h"),
    
    /** Imperial system using Fahrenheit and miles per hour */
    IMPERIAL("°F", "mph");

    private final String temperatureUnit;  // Symbol for temperature unit (°C or °F)
    private final String speedUnit;        // Symbol for speed unit (km/h or mph)

    /**
     * Creates a new UnitSystem with specified unit symbols.
     *
     * @param temperatureUnit Symbol for temperature measurement (e.g., "°C")
     * @param speedUnit Symbol for speed measurement (e.g., "km/h")
     */
    UnitSystem(String temperatureUnit, String speedUnit) {
        this.temperatureUnit = temperatureUnit;
        this.speedUnit = speedUnit;
    }

    /**
     * Gets the symbol for temperature measurement.
     * @return Temperature unit symbol (°C or °F)
     */
    public String getTemperatureUnit() {
        return temperatureUnit;
    }

    /**
     * Gets the symbol for wind speed measurement.
     * @return Speed unit symbol (km/h or mph)
     */
    public String getSpeedUnit() {
        return speedUnit;
    }
}