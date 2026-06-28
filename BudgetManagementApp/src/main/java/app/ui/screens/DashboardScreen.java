package app.ui.screens;

import app.controllers.BudgetController;
import app.controllers.GoalController;
import app.controllers.TransactionController;
import app.controllers.UserController;
import app.models.Budget;
import app.models.Transaction;
import app.ui.components.BalanceCard;
import app.ui.components.TransactionCard;
import app.ui.layouts.MainLayout;
import app.utils.ThemeManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

import java.util.List;

/**
 * Dashboard home screen showing balance summary, recent transactions, and budget alerts.
 *
 * <p>Traceability: US#10 (Dashboard Overview) — R10.1–R10.3</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class DashboardScreen extends ScrollPane {

    private final MainLayout mainLayout;
    private final TransactionController txCtrl   = TransactionController.getInstance();
    private final BudgetController budgetCtrl    = BudgetController.getInstance();
    private final GoalController goalCtrl        = GoalController.getInstance();

    /**
     * Constructs the dashboard screen.
     *
     * @param mainLayout reference for navigation
     */
    public DashboardScreen(MainLayout mainLayout) {
        this.mainLayout = mainLayout;
        setFitToWidth(true);
        setStyle("-fx-background: " + ThemeManager.BG_PRIMARY + ";" +
                 "-fx-background-color: " + ThemeManager.BG_PRIMARY + ";");

        VBox content = new VBox(24);
        content.setPadding(new Insets(28));

        String userName = UserController.getInstance().getCurrentUser().getFullName();
        Label greeting = new Label("Good day, " + userName + " 👋");
        greeting.setFont(Font.font("System", FontWeight.BOLD, 24));
        greeting.setTextFill(Color.WHITE);

        // Balance card
        double income   = txCtrl.getTotalIncome();
        double expenses = txCtrl.getTotalExpenses();
        double balance  = txCtrl.getBalance();
        BalanceCard balCard = new BalanceCard(balance, income, expenses);

        // Stats row
        HBox statsRow = buildStatsRow();

        // Budget alerts section
        VBox alertsSection = buildBudgetAlerts();

        // Recent Transactions
        VBox recentSection = buildRecentTransactions();

        content.getChildren().addAll(greeting, balCard, statsRow, alertsSection, recentSection);
        setContent(content);
    }

    private HBox buildStatsRow() {
        HBox row = new HBox(16);
        row.setAlignment(Pos.CENTER_LEFT);

        int txCount    = txCtrl.getAllTransactions().size();
        int budgCount  = budgetCtrl.getAllBudgets().size();
        long goalCount = goalCtrl.getActiveGoalCount();

        row.getChildren().addAll(
            statCard("📊 Transactions", String.valueOf(txCount),  ThemeManager.ACCENT_BLUE),
            statCard("💰 Budgets",      String.valueOf(budgCount), ThemeManager.ACCENT_GREEN),
            statCard("🎯 Active Goals", String.valueOf(goalCount),  ThemeManager.ACCENT_PURPLE)
        );
        HBox.setHgrow(row, Priority.ALWAYS);
        return row;
    }

    private VBox statCard(String label, String value, String color) {
        VBox card = new VBox(6);
        card.setPadding(new Insets(18, 22, 18, 22));
        card.setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                      "-fx-background-radius: 14;");
        HBox.setHgrow(card, Priority.ALWAYS);

        Label lbl = new Label(label);
        lbl.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));
        lbl.setFont(Font.font(13));

        Label val = new Label(value);
        val.setTextFill(Color.web(color));
        val.setFont(Font.font("System", FontWeight.BOLD, 26));

        card.getChildren().addAll(lbl, val);
        return card;
    }

    private VBox buildBudgetAlerts() {
        VBox section = new VBox(10);
        List<Budget> alerts = budgetCtrl.getAlertBudgets();
        if (alerts.isEmpty()) return section;

        Label header = sectionHeader("⚠️ Budget Alerts");
        section.getChildren().add(header);

        for (Budget b : alerts) {
            HBox alert = new HBox();
            alert.setPadding(new Insets(12, 16, 12, 16));
            alert.setAlignment(Pos.CENTER_LEFT);
            String color = b.getStatus().equals("Exceeded")
                    ? ThemeManager.ACCENT_RED : ThemeManager.ACCENT_ORANGE;
            alert.setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                           "-fx-background-radius: 12;" +
                           "-fx-border-color: " + color + ";" +
                           "-fx-border-width: 0 0 0 4;" +
                           "-fx-border-radius: 12;");
            String msg = b.getStatus().equals("Exceeded")
                ? String.format("❌ %s — Exceeded by $%.2f",
                    b.getCategory(), b.getSpentAmount() - b.getLimitAmount())
                : String.format("⚠️ %s — %.1f%% used ($%.2f/$%.2f)",
                    b.getCategory(), b.getUsagePercentage(),
                    b.getSpentAmount(), b.getLimitAmount());
            Label l = new Label(msg);
            l.setTextFill(Color.web(color));
            l.setFont(Font.font(13));
            alert.getChildren().add(l);
            section.getChildren().add(alert);
        }
        return section;
    }

    private VBox buildRecentTransactions() {
        VBox section = new VBox(10);
        Label header = sectionHeader("🕐 Recent Transactions");

        Button seeAll = new Button("See All");
        seeAll.setStyle("-fx-background-color: transparent;" +
                        "-fx-text-fill: " + ThemeManager.ACCENT_BLUE + ";" +
                        "-fx-cursor: hand; -fx-font-size: 13px;");
        seeAll.setOnAction(e -> mainLayout.showScreen("transactions"));

        HBox headerRow = new HBox();
        headerRow.setAlignment(Pos.CENTER_LEFT);
        Region sp = new Region(); HBox.setHgrow(sp, Priority.ALWAYS);
        headerRow.getChildren().addAll(header, sp, seeAll);

        section.getChildren().add(headerRow);

        List<Transaction> recent = txCtrl.getRecentTransactions(5);
        if (recent.isEmpty()) {
            Label none = new Label("No transactions yet. Add your first one!");
            none.setTextFill(Color.web(ThemeManager.TEXT_MUTED));
            section.getChildren().add(none);
        } else {
            for (Transaction t : recent) {
                section.getChildren().add(new TransactionCard(t));
            }
        }
        return section;
    }

    private Label sectionHeader(String text) {
        Label l = new Label(text);
        l.setFont(Font.font("System", FontWeight.BOLD, 17));
        l.setTextFill(Color.WHITE);
        return l;
    }
}