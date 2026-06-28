package app;

import app.ui.layouts.AuthLayout;
import app.utils.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Main entry point for the Personal Budget Management Application.
 * Initializes the JavaFX application and launches the authentication screen.
 *
 * <p>Traceability: US#1 (Sign-Up), US#2 (Login) — system starts at auth screen.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class Main extends Application {

    /**
     * JavaFX start method. Sets up primary stage and shows login screen.
     *
     * @param primaryStage the primary application window
     */
    @Override
    public void start(Stage primaryStage) {
        SceneManager.init(primaryStage);
        primaryStage.setTitle("BudgetWise — Smart Financial Management");
        primaryStage.setWidth(1100);
        primaryStage.setHeight(720);
        primaryStage.setMinWidth(900);
        primaryStage.setMinHeight(600);

        // Show authentication layout first (Login/Register)
        SceneManager.navigateTo(new AuthLayout());

        primaryStage.show();
    }

    /**
     * Application main method.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}