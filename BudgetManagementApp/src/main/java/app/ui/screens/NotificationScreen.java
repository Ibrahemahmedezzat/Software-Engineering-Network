package app.ui.screens;

import app.controllers.NotificationController;
import app.models.Notification;
import app.ui.components.NotificationCard;
import app.utils.ThemeManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

import java.util.List;

/**
 * Notifications center screen listing all alerts for the current user.
 *
 * <p>Traceability: US#11 (Notifications Center)</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class NotificationScreen extends ScrollPane {

    private final NotificationController ctrl = NotificationController.getInstance();
    private final VBox listArea = new VBox(10);

    /**
     * Constructs the NotificationScreen.
     */
    public NotificationScreen() {
        setFitToWidth(true);
        setStyle("-fx-background: " + ThemeManager.BG_PRIMARY + ";" +
                 "-fx-background-color: " + ThemeManager.BG_PRIMARY + ";");

        VBox content = new VBox(20);
        content.setPadding(new Insets(28));

        Label header = new Label("🔔 Notifications");
        header.setFont(Font.font("System", FontWeight.BOLD, 22));
        header.setTextFill(Color.WHITE);

        Button markAllBtn = new Button("Mark All as Read");
        markAllBtn.setStyle("-fx-background-color: " + ThemeManager.ACCENT_BLUE + ";" +
                            "-fx-text-fill: white; -fx-background-radius: 10;" +
                            "-fx-cursor: hand; -fx-padding: 8 16;");
        markAllBtn.setOnAction(e -> { ctrl.markAllAsRead(); refreshList(); });

        Button clearBtn = new Button("Clear All");
        clearBtn.setStyle("-fx-background-color: " + ThemeManager.ACCENT_RED + ";" +
                          "-fx-text-fill: white; -fx-background-radius: 10;" +
                          "-fx-cursor: hand; -fx-padding: 8 16;");
        clearBtn.setOnAction(e -> { ctrl.clearAll(); refreshList(); });

        HBox actions = new HBox(10, markAllBtn, clearBtn);
        actions.setAlignment(Pos.CENTER_LEFT);

        content.getChildren().addAll(header, actions, listArea);
        refreshList();
        setContent(content);
    }

    private void refreshList() {
        listArea.getChildren().clear();
        List<Notification> notifications = ctrl.getAll();
        if (notifications.isEmpty()) {
            Label none = new Label("No new notifications.");
            none.setTextFill(Color.web(ThemeManager.TEXT_MUTED));
            none.setFont(Font.font(14));
            listArea.getChildren().add(none);
        } else {
            notifications.forEach(n -> listArea.getChildren().add(
                new NotificationCard(n, id -> { ctrl.markAsRead(id); refreshList(); })));
        }
    }
}