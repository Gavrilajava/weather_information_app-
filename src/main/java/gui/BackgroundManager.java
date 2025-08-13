package gui;

import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.paint.CycleMethod;
import javafx.geometry.Point2D;
import java.time.LocalTime;

/**
 * Manages dynamic background colors based on time of day.
 * Provides gradient backgrounds that simulate natural lighting conditions.
 */
public class BackgroundManager {
    
    /**
     * Gets the appropriate background for the current time of day.
     * Time ranges:
     * - Sunrise: 5:00-9:59
     * - Daytime: 10:00-16:59
     * - Sunset: 17:00-19:59
     * - Night: 20:00-4:59
     *
     * @return JavaFX Background object with appropriate gradient colors
     */
    public static Background getTimeBasedBackground() {
        LocalTime now = LocalTime.now();
        int hour = now.getHour();

        if (hour >= 5 && hour < 10) {
            return createSunriseBackground();
        } else if (hour >= 10 && hour < 17) {
            return createDaytimeBackground();
        } else if (hour >= 17 && hour < 20) {
            return createSunsetBackground();
        } else {
            return createNightBackground();
        }
    }

    /**
     * Creates a gradient background simulating sunrise colors.
     * Uses deep blue transitioning to warm golden tones.
     */
    private static Background createSunriseBackground() {
        Stop[] stops = new Stop[] {
            new Stop(0, javafx.scene.paint.Color.rgb(70, 100, 150)),
            new Stop(1, javafx.scene.paint.Color.rgb(200, 180, 140))
        };
        return createGradientBackground(stops);
    }

    /**
     * Creates a gradient background simulating daytime colors.
     * Uses sky blue transitioning to light clouds color.
     */
    private static Background createDaytimeBackground() {
        Stop[] stops = new Stop[] {
            new Stop(0, javafx.scene.paint.Color.rgb(60, 120, 190)),
            new Stop(1, javafx.scene.paint.Color.rgb(180, 200, 220))
        };
        return createGradientBackground(stops);
    }

    /**
     * Creates a gradient background simulating sunset colors.
     * Uses warm reddish tones transitioning to soft pink.
     */
    private static Background createSunsetBackground() {
        Stop[] stops = new Stop[] {
            new Stop(0, javafx.scene.paint.Color.rgb(120, 70, 60)),
            new Stop(1, javafx.scene.paint.Color.rgb(180, 140, 160))
        };
        return createGradientBackground(stops);
    }

    /**
     * Creates a gradient background simulating night colors.
     * Uses dark blue tones transitioning to slightly lighter blue.
     */
    private static Background createNightBackground() {
        Stop[] stops = new Stop[] {
            new Stop(0, javafx.scene.paint.Color.rgb(20, 20, 50)),
            new Stop(1, javafx.scene.paint.Color.rgb(40, 40, 70))
        };
        return createGradientBackground(stops);
    }

    /**
     * Creates a linear gradient background with specified color stops.
     * 
     * @param stops Array of color stop points defining the gradient
     * @return Background object with the specified gradient fill
     */
    private static Background createGradientBackground(Stop[] stops) {
        LinearGradient gradient = new LinearGradient(
            0, 0, 0, 1, true,
            CycleMethod.NO_CYCLE,
            stops
        );
        return new Background(new BackgroundFill(gradient, null, null));
    }
}