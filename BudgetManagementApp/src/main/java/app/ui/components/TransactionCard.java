package app.ui.components;

import app.models.Transaction;
import app.utils.ThemeManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

/**
 * Card component displaying a single transaction row.
 *
 * <p>Traceability: US#3 (Add Transaction), US#9 (Transaction History)</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class TransactionCard extends HBox {

    /**
     * Constructs a TransactionCard for the given transaction.
     *
     * @param t the transaction to display
     */
    public TransactionCard(Transaction t) {
        setAlignment(Pos.CENTER_LEFT);
        setSpacing(14);
        setPadding(new Insets(14, 18, 14, 18));
        setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                 "-fx-background-radius: 12;");

        // Category icon circle
        Label icon = new Label(getCategoryEmoji(t.getCategory()));
        icon.setFont(Font.font(20));
        icon.setStyle("-fx-background-color: " + ThemeManager.BG_INPUT + ";" +
                      "-fx-background-radius: 50;" +
                      "-fx-padding: 8;");

        // Details
        VBox details = new VBox(3);
        HBox.setHgrow(details, Priority.ALWAYS);

        Label catLabel = new Label(t.getCategory());
        catLabel.setTextFill(Color.WHITE);
        catLabel.setFont(Font.font("System", FontWeight.BOLD, 14));

        String desc = (t.getDescription() != null && !t.getDescription().isBlank())
                ? t.getDescription() : t.getDate();
        Label descLabel = new Label(desc);
        descLabel.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));
        descLabel.setFont(Font.font(12));

        details.getChildren().addAll(catLabel, descLabel);

        // Amount
        boolean isExpense = t.isExpense();
        String amountStr = (isExpense ? "−" : "+") +
                String.format("$%,.2f", t.getAmount());
        Label amount = new Label(amountStr);
        amount.setFont(Font.font("System", FontWeight.BOLD, 15));
        amount.setTextFill(isExpense
                ? Color.web(ThemeManager.ACCENT_RED)
                : Color.web(ThemeManager.ACCENT_GREEN));

        getChildren().addAll(icon, details, amount);
    }

    private String getCategoryEmoji(String cat) {
        if (cat == null) return "💸";
        return switch (cat.toLowerCase()) {
            case "food & dining"      -> "🍔";
            case "transportation"     -> "🚗";
            case "bills & utilities"  -> "💡";
            case "entertainment"      -> "🎬";
            case "groceries"          -> "🛒";
            case "healthcare"         -> "💊";
            case "shopping"           -> "🛍️";
            case "education"          -> "📚";
            case "travel"             -> "✈️";
            case "salary"             -> "💼";
            case "freelance"          -> "💻";
            default                   -> "💸";
        };
    }
}