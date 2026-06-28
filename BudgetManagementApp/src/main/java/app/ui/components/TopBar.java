package app.ui.components;

import app.controllers.NotificationController;
import app.controllers.UserController;
import app.ui.layouts.MainLayout;
import app.utils.ThemeManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Top navigation bar showing current screen title, notification badge, and logout.
 *
 * <p>SOLID — SRP: Only handles the top bar rendering and actions.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class TopBar extends HBox {

    private final Label titleLabel = new Label("Dashboard");
    private final MainLayout mainLayout;

    /**
     * Constructs the TopBar.
     *
     * @param mainLayout reference for navigation actions
     */
    public TopBar(MainLayout mainLayout) {
        this.mainLayout = mainLayout;
        setAlignment(Pos.CENTER_LEFT);
        setPadding(new Insets(16, 24, 16, 24));
        setSpacing(16);
        setStyle("-fx-background-color: " + ThemeManager.BG_SECONDARY + ";" +
                 "-fx-border-color: " + ThemeManager.BG_CARD + ";" +
                 "-fx-border-width: 0 0 1 0;");

        titleLabel.setTextFill(Color.WHITE);
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 20));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Notification bell button
        long unread = NotificationController.getInstance().getUnreadCount();
        String bellText = unread > 0 ? "🔔 " + unread : "🔔";
        Button bellBtn = new Button(bellText);
        styleIconBtn(bellBtn, unread > 0 ? ThemeManager.ACCENT_ORANGE : ThemeManager.TEXT_SECONDARY);
        bellBtn.setOnAction(e -> mainLayout.showScreen("notifications"));

        // Logout button
        Button logoutBtn = new Button("⏻  Logout");
        styleIconBtn(logoutBtn, ThemeManager.ACCENT_RED);
        logoutBtn.setOnAction(e -> UserController.getInstance().logout());

        getChildren().addAll(titleLabel, spacer, bellBtn, logoutBtn);
    }

    /**
     * Updates the title label text.
     *
     * @param title new screen title
     */
    public void setTitle(String title) {
        titleLabel.setText(title);
    }

    private void styleIconBtn(Button btn, String color) {
        btn.setStyle("-fx-background-color: transparent;" +
                     "-fx-text-fill: " + color + ";" +
                     "-fx-font-size: 14px;" +
                     "-fx-cursor: hand;");
        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                "-fx-text-fill: " + color + ";" +
                "-fx-font-size: 14px;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"));
        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-text-fill: " + color + ";" +
                "-fx-font-size: 14px;" +
                "-fx-cursor: hand;"));
    }
}