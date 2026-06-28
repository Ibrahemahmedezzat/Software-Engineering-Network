package app.ui.components;

import app.models.Budget;
import app.utils.ThemeManager;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

import java.util.function.Consumer;

/**
 * Card component showing budget progress bar, amounts, and status.
 *
 * <p>Traceability: US#4, US#5 — R6.1–R6.3 budget display and alerts.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class BudgetCard extends VBox {

    /**
     * Constructs a BudgetCard.
     *
     * @param b        the budget to display
     * @param onDelete callback receiving budget ID when delete is clicked
     */
    public BudgetCard(Budget b, Consumer<String> onDelete) {
        setSpacing(10);
        setPadding(new Insets(16, 18, 16, 18));
        setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                 "-fx-background-radius: 14;");

        String statusColor = switch (b.getStatus()) {
            case "Exceeded"   -> ThemeManager.ACCENT_RED;
            case "Near Limit" -> ThemeManager.ACCENT_ORANGE;
            default           -> ThemeManager.ACCENT_GREEN;
        };

        // Header row
        Label catLbl = new Label(b.getCategory());
        catLbl.setFont(Font.font("System", FontWeight.BOLD, 15));
        catLbl.setTextFill(Color.WHITE);

        Label statusLbl = new Label(b.getStatus());
        statusLbl.setStyle("-fx-background-color: " + statusColor + "22;" +
                           "-fx-text-fill: " + statusColor + ";" +
                           "-fx-background-radius: 20; -fx-padding: 3 10;");
        statusLbl.setFont(Font.font(12));

        Region sp = new Region(); HBox.setHgrow(sp, Priority.ALWAYS);
        Button delBtn = new Button("✕");
        delBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: " +
                ThemeManager.TEXT_MUTED + "; -fx-cursor: hand;");
        delBtn.setOnAction(e -> onDelete.accept(b.getId()));

        HBox headerRow = new HBox(10, catLbl, sp, statusLbl, delBtn);

        // Amounts
        Label amounts = new Label(String.format("$%.2f spent of $%.2f limit  |  $%.2f remaining",
                b.getSpentAmount(), b.getLimitAmount(), b.getRemainingAmount()));
        amounts.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));
        amounts.setFont(Font.font(12));

        // Progress bar
        ProgressBar bar = new ProgressBar(Math.min(b.getUsagePercentage() / 100.0, 1.0));
        bar.setMaxWidth(Double.MAX_VALUE);
        bar.setPrefHeight(8);
        bar.setStyle("-fx-accent: " + statusColor + ";" +
                     "-fx-background-color: " + ThemeManager.BG_INPUT + ";" +
                     "-fx-background-radius: 4; -fx-control-inner-background: " +
                     ThemeManager.BG_INPUT + ";");

        Label pctLbl = new Label(String.format("%.1f%%", b.getUsagePercentage()));
        pctLbl.setTextFill(Color.web(statusColor));
        pctLbl.setFont(Font.font("System", FontWeight.BOLD, 13));

        getChildren().addAll(headerRow, amounts, bar, pctLbl);
    }
}