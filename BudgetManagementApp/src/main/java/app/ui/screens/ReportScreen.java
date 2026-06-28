package app.ui.screens;

import app.controllers.ReportController;
import app.utils.ThemeManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

import java.util.Map;

/**
 * Reports screen with dynamic PieChart and BarChart from TransactionService data.
 *
 * <p>Traceability: US#7 (View Reports and Analytics) — R7.1–R7.3</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class ReportScreen extends ScrollPane {

    private final ReportController ctrl = ReportController.getInstance();

    /**
     * Constructs the ReportScreen with live chart data.
     */
    public ReportScreen() {
        setFitToWidth(true);
        setStyle("-fx-background: " + ThemeManager.BG_PRIMARY + ";" +
                 "-fx-background-color: " + ThemeManager.BG_PRIMARY + ";");

        VBox content = new VBox(28);
        content.setPadding(new Insets(28));
        content.setStyle("-fx-background-color: " + ThemeManager.BG_PRIMARY + ";");

        Label header = new Label("Reports & Analytics 📊");
        header.setFont(Font.font("System", FontWeight.BOLD, 22));
        header.setTextFill(Color.WHITE);

        // Summary row
        HBox summary = buildSummaryRow();

        // Pie chart — expenses by category
        VBox pieSection = buildPieSection();

        // Bar chart — income vs expenses monthly
        VBox barSection = buildBarSection();

        // Insight
        VBox insightSection = buildInsightSection();

        content.getChildren().addAll(header, summary, pieSection, barSection, insightSection);
        setContent(content);
    }

    private HBox buildSummaryRow() {
        HBox row = new HBox(16);
        row.setAlignment(Pos.CENTER_LEFT);

        row.getChildren().addAll(
            summaryCard("Total Income",   ctrl.getTotalIncome(),   ThemeManager.ACCENT_GREEN),
            summaryCard("Total Expenses", ctrl.getTotalExpenses(),  ThemeManager.ACCENT_RED),
            summaryCard("Net Balance",
                ctrl.getTotalIncome() - ctrl.getTotalExpenses(),
                ThemeManager.ACCENT_BLUE)
        );
        return row;
    }

    private VBox summaryCard(String label, double value, String color) {
        VBox c = new VBox(5);
        c.setPadding(new Insets(16, 20, 16, 20));
        c.setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                   "-fx-background-radius: 14;");
        HBox.setHgrow(c, Priority.ALWAYS);

        Label lbl = new Label(label);
        lbl.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));
        lbl.setFont(Font.font(12));

        Label val = new Label(String.format("$%,.2f", value));
        val.setTextFill(Color.web(color));
        val.setFont(Font.font("System", FontWeight.BOLD, 20));

        c.getChildren().addAll(lbl, val);
        return c;
    }

    /**
     * Builds the PieChart section from dynamic expense-by-category data.
     * Data fetched from TransactionService via ReportController.
     *
     * <p>Traceability: US#7 — R7.3 pie chart expenses by category.</p>
     */
    private VBox buildPieSection() {
        VBox section = new VBox(14);
        section.setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                         "-fx-background-radius: 16; -fx-padding: 20;");

        Label title = new Label("Expenses by Category");
        title.setFont(Font.font("System", FontWeight.BOLD, 16));
        title.setTextFill(Color.WHITE);

        Map<String, Double> pieData = ctrl.getPieData();

        if (pieData.isEmpty()) {
            Label none = new Label("No expense data available for this period.");
            none.setTextFill(Color.web(ThemeManager.TEXT_MUTED));
            section.getChildren().addAll(title, none);
            return section;
        }

        ObservableList<PieChart.Data> data = FXCollections.observableArrayList();
        pieData.forEach((cat, amt) ->
            data.add(new PieChart.Data(cat + String.format(" ($%.0f)", amt), amt)));

        PieChart pie = new PieChart(data);
        pie.setTitle("");
        pie.setLegendVisible(true);
        pie.setPrefHeight(300);
        pie.setStyle("-fx-background-color: transparent;");
        pie.lookup(".chart-title") ;

        section.getChildren().addAll(title, pie);
        return section;
    }

    /**
     * Builds the BarChart section comparing income vs expenses per month.
     * Data fetched dynamically from TransactionService via ReportController.
     *
     * <p>Traceability: US#7 — R7.2, R7.3 bar chart income vs expenses.</p>
     */
    private VBox buildBarSection() {
        VBox section = new VBox(14);
        section.setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                         "-fx-background-radius: 16; -fx-padding: 20;");

        Label title = new Label("Income vs Expenses (Last 6 Months)");
        title.setFont(Font.font("System", FontWeight.BOLD, 16));
        title.setTextFill(Color.WHITE);

        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setTickLabelFill(Color.web(ThemeManager.TEXT_SECONDARY));

        NumberAxis yAxis = new NumberAxis();
        yAxis.setTickLabelFill(Color.web(ThemeManager.TEXT_SECONDARY));
        yAxis.setLabel("Amount ($)");

        BarChart<String, Number> bar = new BarChart<>(xAxis, yAxis);
        bar.setTitle("");
        bar.setPrefHeight(300);
        bar.setStyle("-fx-background-color: transparent;");
        bar.setLegendVisible(true);

        XYChart.Series<String, Number> incomeSeries  = new XYChart.Series<>();
        incomeSeries.setName("Income");
        XYChart.Series<String, Number> expenseSeries = new XYChart.Series<>();
        expenseSeries.setName("Expenses");

        Map<String, double[]> monthly = ctrl.getBarData();
        monthly.forEach((month, vals) -> {
            incomeSeries.getData().add(new XYChart.Data<>(month, vals[0]));
            expenseSeries.getData().add(new XYChart.Data<>(month, vals[1]));
        });

        bar.getData().addAll(incomeSeries, expenseSeries);
        section.getChildren().addAll(title, bar);
        return section;
    }

    private VBox buildInsightSection() {
        VBox section = new VBox(10);
        section.setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                         "-fx-background-radius: 16; -fx-padding: 20;");

        Label title = new Label("💡 Insight");
        title.setFont(Font.font("System", FontWeight.BOLD, 15));
        title.setTextFill(Color.web(ThemeManager.ACCENT_BLUE));

        Label insight = new Label(ctrl.getInsight());
        insight.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));
        insight.setWrapText(true);
        insight.setFont(Font.font(13));

        section.getChildren().addAll(title, insight);
        return section;
    }
}