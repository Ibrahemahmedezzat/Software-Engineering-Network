package app.ui.layouts;

import app.ui.components.Sidebar;
import app.ui.components.TopBar;
import app.ui.screens.*;
import app.utils.ThemeManager;
import javafx.scene.layout.*;

/**
 * Main application layout containing Sidebar + TopBar + content area.
 * All main screens are swapped into the content area via showScreen().
 *
 * <p>SOLID — SRP: Only manages the main layout composition.</p>
 * <p>Design Pattern — <b>Factory Method</b>: createScreen() acts as a factory
 * that instantiates the correct screen object based on screen name.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class MainLayout extends BorderPane {

    private final StackPane contentArea = new StackPane();
    private final Sidebar   sidebar;
    private final TopBar    topBar;

    /**
     * Constructs the main layout with sidebar, topbar, and default dashboard.
     */
    public MainLayout() {
        setStyle("-fx-background-color: " + ThemeManager.BG_PRIMARY + ";");

        sidebar = new Sidebar(this);
        topBar  = new TopBar(this);

        setLeft(sidebar);
        setTop(topBar);
        setCenter(contentArea);

        contentArea.setStyle("-fx-background-color: " + ThemeManager.BG_PRIMARY + ";");

        // Default screen on login
        showScreen("dashboard");
    }

    /**
     * Navigates to a named screen by replacing the content area.
     * Factory Method pattern — creates the right screen from a string key.
     *
     * <p>Traceability: Navigation across US#1–US#12 screens.</p>
     *
     * @param screenName name key: "dashboard", "transactions", "budget",
     *                   "goals", "reports", "notifications", "settings"
     */
    public void showScreen(String screenName) {
        topBar.setTitle(getTitle(screenName));
        sidebar.setActive(screenName);

        switch (screenName) {
            case "dashboard"      -> contentArea.getChildren().setAll(new DashboardScreen(this));
            case "transactions"   -> contentArea.getChildren().setAll(new TransactionScreen());
            case "budget"         -> contentArea.getChildren().setAll(new BudgetScreen());
            case "goals"          -> contentArea.getChildren().setAll(new GoalScreen());
            case "reports"        -> contentArea.getChildren().setAll(new ReportScreen());
            case "notifications"  -> contentArea.getChildren().setAll(new NotificationScreen());
            case "settings"       -> contentArea.getChildren().setAll(new SettingsScreen());
            default               -> contentArea.getChildren().setAll(new DashboardScreen(this));
        }
    }

    private String getTitle(String screen) {
        return switch (screen) {
            case "dashboard"     -> "Dashboard";
            case "transactions"  -> "Transactions";
            case "budget"        -> "Budgets";
            case "goals"         -> "Financial Goals";
            case "reports"       -> "Reports & Analytics";
            case "notifications" -> "Notifications";
            case "settings"      -> "Settings";
            default              -> "BudgetWise";
        };
    }
}