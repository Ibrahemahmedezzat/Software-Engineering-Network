package app.utils;

import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * Utility class managing JavaFX scene and navigation transitions.
 *
 * <p>SOLID — SRP: Handles only screen navigation.</p>
 * <p>Design Pattern — <b>Singleton</b>: Single navigation manager for the app.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class SceneManager {

    private static Stage primaryStage;
    private static Scene mainScene;

    /**
     * Initializes the SceneManager with the primary application stage.
     *
     * @param stage the JavaFX primary stage
     */
    public static void init(Stage stage) {
        primaryStage = stage;
    }

    /**
     * Navigates to a new layout/screen by replacing the scene root.
     *
     * @param root the root Pane of the new screen
     */
    public static void navigateTo(Pane root) {
        if (mainScene == null) {
            mainScene = new Scene(root);
            primaryStage.setScene(mainScene);
        } else {
            mainScene.setRoot(root);
        }
    }

    /**
     * Returns the primary stage.
     *
     * @return the primary JavaFX stage
     */
    public static Stage getPrimaryStage() {
        return primaryStage;
    }
}