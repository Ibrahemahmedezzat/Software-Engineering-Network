package app.utils;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;

import java.util.Optional;

/**
 * Utility class for showing styled JavaFX alert dialogs.
 *
 * <p>SOLID — SRP: Only handles dialog presentation logic.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class AlertUtil {

    private AlertUtil() {}

    /**
     * Shows an error dialog with a title and message.
     *
     * @param title   dialog title
     * @param message error message
     */
    public static void showError(String title, String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Shows an informational success dialog.
     *
     * @param title   dialog title
     * @param message success message
     */
    public static void showSuccess(String title, String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Shows a confirmation dialog and returns true if user confirms.
     *
     * @param title   dialog title
     * @param message confirmation message
     * @return true if OK was clicked
     */
    public static boolean showConfirmation(String title, String message) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }

    /**
     * Shows a warning dialog.
     *
     * @param title   dialog title
     * @param message warning message
     */
    public static void showWarning(String title, String message) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}