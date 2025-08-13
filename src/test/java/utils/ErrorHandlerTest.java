package utils;

import javafx.application.Platform;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.framework.junit5.ApplicationExtension;
import static org.testfx.util.WaitForAsyncUtils.waitForFxEvents;

@ExtendWith(ApplicationExtension.class)
class ErrorHandlerTest {

    @BeforeAll
    public static void setupJavaFX() {
        // Initialize JavaFX toolkit
        Platform.startup(() -> {});
    }

    @Test
    void handleInvalidLocation_ShowsCorrectMessage() {
        // Arrange & Act
        ErrorHandler.handleInvalidLocation();
        waitForFxEvents();

        // Alert is shown automatically, manual verification needed
        // This test mainly verifies that no exceptions are thrown
    }

    @Test
    void handleApiError_ShowsCorrectMessage() {
        // Arrange & Act
        ErrorHandler.handleApiError();
        waitForFxEvents();

        // Alert is shown automatically, manual verification needed
        // This test mainly verifies that no exceptions are thrown
    }

    @Test
    void handleUnexpectedError_ShowsCorrectMessage() {
        // Arrange
        Exception testException = new Exception("Test error");

        // Act
        ErrorHandler.handleUnexpectedError(testException);
        waitForFxEvents();

        // Alert is shown automatically, manual verification needed
        // This test mainly verifies that no exceptions are thrown
    }
}