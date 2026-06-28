package app.ui.components;

import app.models.Goal;
import app.utils.ThemeManager;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

/**
 * Card component displaying a single savings goal with progress bar.
 *
 * <p>Traceability: US#6 — R8.2 progress display.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class GoalCard extends VBox {

    /**
     * Constructs a GoalCard.
     *
     * @param g            goal to display
     * @param onContribute callback (goalId, amount) for contributions
     * @param onDelete     callback (goalId) for deletion
     */
    public GoalCard(Goal g, BiConsumer<String, Double> onContribute, Consumer<String> onDelete) {
        setSpacing(10);
        setPadding(new Insets(16, 18, 16, 18));
        setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                 "-fx-background-radius: 14;");

        String statusColor = g.getStatus().equals("Completed")
                ? ThemeManager.ACCENT_GREEN : ThemeManager.ACCENT_BLUE;

        Label nameLbl = new Label(g.getName());
        nameLbl.setFont(Font.font("System", FontWeight.BOLD, 15));
        nameLbl.setTextFill(Color.WHITE);

        Label statusLbl = new Label(g.getStatus());
        statusLbl.setStyle("-fx-background-color: " + statusColor + "22;" +
                           "-fx-text-fill: " + statusColor + ";" +
                           "-fx-background-radius: 20; -fx-padding: 3 10;");

        Region sp = new Region(); HBox.setHgrow(sp, Priority.ALWAYS);
        Button delBtn = new Button("✕");
        delBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: " +
                ThemeManager.TEXT_MUTED + "; -fx-cursor: hand;");
        delBtn.setOnAction(e -> onDelete.accept(g.getId()));
        HBox headerRow = new HBox(10, nameLbl, sp, statusLbl, delBtn);

        Label deadlineLbl = new Label("Deadline: " + g.getDeadline());
        deadlineLbl.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));
        deadlineLbl.setFont(Font.font(12));

        Label amountsLbl = new Label(String.format("$%.2f saved of $%.2f  |  $%.2f remaining",
                g.getCurrentAmount(), g.getTargetAmount(), g.getRemainingAmount()));
        amountsLbl.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));
        amountsLbl.setFont(Font.font(12));

        ProgressBar bar = new ProgressBar(g.getProgressPercentage() / 100.0);
        bar.setMaxWidth(Double.MAX_VALUE);
        bar.setPrefHeight(8);
        bar.setStyle("-fx-accent: " + statusColor + ";" +
                     "-fx-control-inner-background: " + ThemeManager.BG_INPUT + ";");

        Label pctLbl = new Label(String.format("%.1f%% complete", g.getProgressPercentage()));
        pctLbl.setTextFill(Color.web(statusColor));
        pctLbl.setFont(Font.font("System", FontWeight.BOLD, 13));

        // Contribute row
        TextField contribField = new TextField();
        contribField.setPromptText("Add savings amount...");
        contribField.setPrefWidth(160);
        contribField.setStyle("-fx-background-color: " + ThemeManager.BG_INPUT + ";" +
                "-fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 6 10;");

        Button contribBtn = new Button("+ Add");
        contribBtn.setStyle("-fx-background-color: " + statusColor + ";" +
                "-fx-text-fill: white; -fx-background-radius: 8; -fx-cursor: hand;");
        contribBtn.setOnAction(e -> {
            try {
                double amt = Double.parseDouble(contribField.getText().trim());
                if (amt > 0) onContribute.accept(g.getId(), amt);
                contribField.setText("");
            } catch (NumberFormatException ignored) {}
        });

        HBox contribRow = new HBox(8, contribField, contribBtn);

        getChildren().addAll(headerRow, deadlineLbl, amountsLbl, bar, pctLbl, contribRow);
    }
}