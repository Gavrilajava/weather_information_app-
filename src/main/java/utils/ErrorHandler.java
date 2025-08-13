package utils;

import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

/**
 * Centralizes error handling for the weather application.
 * Provides consistent error messaging and display across the application.
 */
public class ErrorHandler {

    /**
     * Displays an error message dialog to the user.
     * Uses JavaFX Alert for consistent styling with the application.
     *
     * @param message The error message to display
     */
    public static void showError(String message) {
        Platform.runLater(() -> {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        });
    }

    /**
     * Handles invalid location input errors.
     * Called when the user enters an empty or invalid location.
     */
    public static void handleInvalidLocation() {
        showError("Location not found. Please enter a valid city name or coordinates.\n\n" +
                  "Examples:\n" +
                  "- London\n" +
                  "- New York\n" +
                  "- 40.7128,-74.0060");
    }

    /**
     * Handles API-related errors.
     * Called when weather data cannot be retrieved from the API.
     */
    public static void handleApiError() {
        showError("Unable to connect to weather service.\n" +
                  "Please check your internet connection and try again.");
    }

    /**
     * Handles unexpected runtime errors.
     * Displays the exception message to help with debugging.
     *
     * @param e The exception that was caught
     */
    public static void handleUnexpectedError(Exception e) {
        showError("An unexpected error occurred: " + e.getMessage());
    }
}