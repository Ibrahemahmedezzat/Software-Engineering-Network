package app.ui.components;

import app.utils.ThemeManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

/**
 * Gradient card showing total balance, income, and expenses.
 *
 * <p>Traceability: US#10 — R10.2 total income/expense/balance display.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class BalanceCard extends VBox {

    /**
     * Constructs the BalanceCard.
     *
     * @param balance  current balance
     * @param income   total income
     * @param expenses total expenses
     */
    public BalanceCard(double balance, double income, double expenses) {
        setSpacing(10);
        setPadding(new Insets(24, 28, 24, 28));
        setStyle("-fx-background-color: " + ThemeManager.GRAD_BLUE_PURPLE + ";" +
                 "-fx-background-radius: 18;");
        setMaxWidth(Double.MAX_VALUE);

        Label balLabel = new Label("Total Balance");
        balLabel.setTextFill(Color.web("#FFFFFFAA"));
        balLabel.setFont(Font.font(13));

        Label balValue = new Label(String.format("$%,.2f", balance));
        balValue.setFont(Font.font("System", FontWeight.BOLD, 34));
        balValue.setTextFill(Color.WHITE);

        HBox sub = new HBox(32);
        sub.setAlignment(Pos.CENTER_LEFT);
        sub.getChildren().addAll(
            subStat("↑ Income",   income,   ThemeManager.ACCENT_GREEN),
            subStat("↓ Expenses", expenses, ThemeManager.ACCENT_RED)
        );

        getChildren().addAll(balLabel, balValue, sub);
    }

    private VBox subStat(String label, double value, String color) {
        VBox v = new VBox(3);
        Label lbl = new Label(label);
        lbl.setTextFill(Color.web("#FFFFFFBB"));
        lbl.setFont(Font.font(12));

        Label val = new Label(String.format("$%,.2f", value));
        val.setTextFill(Color.web(color));
        val.setFont(Font.font("System", FontWeight.BOLD, 16));

        v.getChildren().addAll(lbl, val);
        return v;
    }
}