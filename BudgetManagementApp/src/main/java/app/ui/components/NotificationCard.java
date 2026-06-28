package app.ui.components;

import app.models.Notification;
import app.utils.ThemeManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.function.Consumer;

/**
 * Card for a single notification with read/unread indicator.
 *
 * <p>Traceability: US#11 — unread indicator and mark-as-read action.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class NotificationCard extends HBox {

    /**
     * Constructs a NotificationCard.
     *
     * @param n          notification to display
     * @param onMarkRead callback with notification ID when marked as read
     */
    public NotificationCard(Notification n, Consumer<String> onMarkRead) {
        setAlignment(Pos.CENTER_LEFT);
        setSpacing(14);
        setPadding(new Insets(14, 18, 14, 18));

        String bgColor = n.isRead() ? ThemeManager.BG_CARD : ThemeManager.BG_SECONDARY;
        String borderColor = switch (n.getType()) {
            case Notification.TYPE_BUDGET_EXCEEDED -> ThemeManager.ACCENT_RED;
            case Notification.TYPE_BUDGET_ALERT    -> ThemeManager.ACCENT_ORANGE;
            case Notification.TYPE_GOAL_COMPLETE   -> ThemeManager.ACCENT_GREEN;
            default                                -> ThemeManager.ACCENT_BLUE;
        };

        setStyle("-fx-background-color: " + bgColor + ";" +
                 "-fx-background-radius: 12;" +
                 "-fx-border-color: " + borderColor + ";" +
                 "-fx-border-width: 0 0 0 4;" +
                 "-fx-border-radius: 12;");

        // Unread dot
        if (!n.isRead()) {
            Label dot = new Label("●");
            dot.setTextFill(Color.web(ThemeManager.ACCENT_BLUE));
            dot.setFont(Font.font(8));
            getChildren().add(dot);
        }

        // Content
        VBox content = new VBox(4);
        HBox.setHgrow(content, Priority.ALWAYS);

        Label msgLbl = new Label(n.getMessage());
        msgLbl.setTextFill(Color.WHITE);
        msgLbl.setFont(Font.font(13));
        msgLbl.setWrapText(true);

        String time = LocalDateTime.ofInstant(
            Instant.ofEpochMilli(n.getTimestamp()), ZoneId.systemDefault())
            .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        Label timeLbl = new Label(time);
        timeLbl.setTextFill(Color.web(ThemeManager.TEXT_MUTED));
        timeLbl.setFont(Font.font(11));

        content.getChildren().addAll(msgLbl, timeLbl);

        // Mark read button (only if unread)
        if (!n.isRead()) {
            Button markBtn = new Button("✓");
            markBtn.setStyle("-fx-background-color: transparent;" +
                    "-fx-text-fill: " + ThemeManager.ACCENT_GREEN + ";" +
                    "-fx-cursor: hand; -fx-font-size: 14px;");
            markBtn.setOnAction(e -> onMarkRead.accept(n.getId()));
            getChildren().addAll(content, markBtn);
        } else {
            getChildren().add(content);
        }
    }
}