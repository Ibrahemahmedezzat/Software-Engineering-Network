package app.ui.layouts;

import app.ui.screens.LoginScreen;
import app.ui.screens.RegisterScreen;
import app.utils.ThemeManager;
import javafx.geometry.Pos;
import javafx.scene.layout.*;

/**
 * Layout container for authentication screens (Login / Register).
 * Shows a centered card on a dark gradient background.
 *
 * <p>SOLID — SRP: Only lays out the auth area.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class AuthLayout extends StackPane {

    private final StackPane contentArea = new StackPane();

    /**
     * Constructs the auth layout and shows the login screen by default.
     */
    public AuthLayout() {
        setStyle("-fx-background-color: " + ThemeManager.BG_PRIMARY + ";");
        setAlignment(Pos.CENTER);

        contentArea.setMaxWidth(420);
        contentArea.setMaxHeight(Double.MAX_VALUE);

        showLogin();
        getChildren().add(contentArea);
    }

    /**
     * Switches the auth card to the login screen.
     */
    public void showLogin() {
        contentArea.getChildren().setAll(new LoginScreen(this));
    }

    /**
     * Switches the auth card to the registration screen.
     */
    public void showRegister() {
        contentArea.getChildren().setAll(new RegisterScreen(this));
    }
}