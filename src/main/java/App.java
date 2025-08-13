package com.weatherapp;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import gui.MainWindow;
import utils.ErrorHandler;

/**
 * Main application class for the Weather Information App.
 * Handles application initialization and window setup.
 * Extends JavaFX Application class to create a GUI application.
 */
public class App extends Application {
    
    /**
     * Entry point for the JavaFX application.
     * Initializes the main window and sets up the primary stage.
     * 
     * @param primaryStage The primary stage provided by JavaFX runtime
     */
    @Override
    public void start(Stage primaryStage) {
        // Verify API key is available in environment
        String apiKey = System.getenv("WEATHER_API_KEY");
        if (apiKey == null || apiKey.trim().isEmpty()) {
            ErrorHandler.showError("WEATHER_API_KEY environment variable is not set");
            System.exit(1);
            return;
        }

        // Initialize main window and create scene
        MainWindow mainWindow = new MainWindow(apiKey);
        Scene scene = new Scene(mainWindow.getContent(), 400, 500);
        
        // Configure and display the primary stage
        primaryStage.setTitle("Weather Information");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Application entry point.
     * Launches the JavaFX application.
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        launch(args);
    }
}