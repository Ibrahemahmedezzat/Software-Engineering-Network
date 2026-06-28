package app.ui.components;

import app.ui.layouts.MainLayout;
import app.utils.ThemeManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.HashMap;
import java.util.Map;

/**
 * Sidebar navigation component with icon buttons for each main screen.
 * Icons are loaded from /app/ui/assets/icons/ using getResourceAsStream().
 *
 * <p>SOLID — SRP: Only handles sidebar navigation rendering.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class Sidebar extends VBox {

    private final MainLayout mainLayout;
    private final Map<String, VBox> navItems = new HashMap<>();
    private String activeScreen = "dashboard";

    private static final String[][] NAV_ITEMS = {
        {"dashboard",     "Dashboard",     "dashboard.png"},
        {"transactions",  "Transactions",  "transactions.png"},
        {"budget",        "Budgets",       "budgets.png"},
        {"goals",         "Financial Goals","goals.png"},
        {"reports",       "Reports",       "dashboard.png"},
        {"notifications", "Notifications", "notifications.png"},
        {"settings",      "Settings",      "settings.png"},
    };

    /**
     * Constructs the sidebar.
     *
     * @param mainLayout reference to switch screens
     */
    public Sidebar(MainLayout mainLayout) {
        this.mainLayout = mainLayout;
        setPrefWidth(ThemeManager.SIDEBAR_WIDTH);
        setStyle("-fx-background-color: " + ThemeManager.BG_SIDEBAR + ";");
        setPadding(new Insets(0, 0, 20, 0));
        setSpacing(4);

        addLogo();
        addNavItems();
    }

    private void addLogo() {
        Label logo = new Label("💰 BudgetWise");
        logo.setTextFill(Color.WHITE);
        logo.setFont(Font.font("System", FontWeight.BOLD, 18));
        logo.setPadding(new Insets(28, 20, 28, 20));
        getChildren().add(logo);
    }

    private void addNavItems() {
        for (String[] item : NAV_ITEMS) {
            String key    = item[0];
            String label  = item[1];
            String icon   = item[2];

            VBox navItem = createNavItem(key, label, icon);
            navItems.put(key, navItem);
            getChildren().add(navItem);
        }
    }

    /**
     * Creates a single sidebar navigation item with icon and label.
     *
     * @param key   screen key
     * @param label display label
     * @param icon  icon filename
     * @return styled VBox for the nav item
     */
    private VBox createNavItem(String key, String label, String icon) {
        HBox row = new HBox(12);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(13, 20, 13, 20));

        // Icon
        ImageView iv = loadIcon(icon, 22);
        Label lbl = new Label(label);
        lbl.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));
        lbl.setFont(Font.font("System", FontWeight.NORMAL, 14));

        row.getChildren().addAll(iv, lbl);

        VBox wrapper = new VBox(row);
        wrapper.setOnMouseClicked(e -> mainLayout.showScreen(key));
        wrapper.setOnMouseEntered(e -> {
            if (!key.equals(activeScreen)) {
                wrapper.setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                        "-fx-cursor: hand;");
            }
        });
        wrapper.setOnMouseExited(e -> {
            if (!key.equals(activeScreen)) {
                wrapper.setStyle("-fx-background-color: transparent;");
            }
        });
        return wrapper;
    }

    /**
     * Highlights the active screen's nav item.
     *
     * @param screen the currently active screen key
     */
    public void setActive(String screen) {
        // Reset previous
        if (navItems.containsKey(activeScreen)) {
            navItems.get(activeScreen).setStyle("-fx-background-color: transparent;");
            VBox old = navItems.get(activeScreen);
            if (!old.getChildren().isEmpty() && old.getChildren().get(0) instanceof HBox row) {
                if (row.getChildren().size() > 1 && row.getChildren().get(1) instanceof Label l)
                    l.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));
            }
        }
        activeScreen = screen;
        if (navItems.containsKey(screen)) {
            navItems.get(screen).setStyle(
                "-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                "-fx-border-color: " + ThemeManager.ACCENT_BLUE + ";" +
                "-fx-border-width: 0 0 0 3;");
            VBox active = navItems.get(screen);
            if (!active.getChildren().isEmpty() && active.getChildren().get(0) instanceof HBox row) {
                if (row.getChildren().size() > 1 && row.getChildren().get(1) instanceof Label l)
                    l.setTextFill(Color.web(ThemeManager.ACCENT_BLUE));
            }
        }
    }

    /**
     * Loads an icon image from resources using getResourceAsStream().
     *
     * @param filename icon filename
     * @param size     desired width/height in pixels
     * @return configured ImageView
     */
    private ImageView loadIcon(String filename, int size) {
        try {
            var stream = getClass().getResourceAsStream(
                "/app/ui/assets/icons/" + filename);
            if (stream != null) {
                ImageView iv = new ImageView(new Image(stream));
                iv.setFitWidth(size);
                iv.setFitHeight(size);
                iv.setPreserveRatio(true);
                return iv;
            }
        } catch (Exception ignored) {}
        // Fallback: empty placeholder
        ImageView iv = new ImageView();
        iv.setFitWidth(size);
        iv.setFitHeight(size);
        return iv;
    }
}