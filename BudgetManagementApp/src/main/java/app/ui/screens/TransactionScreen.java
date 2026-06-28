package app.ui.screens;

import app.controllers.TransactionController;
import app.models.Transaction;
import app.ui.components.TransactionCard;
import app.utils.AlertUtil;
import app.utils.ThemeManager;
import app.utils.Validation;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Screen for viewing, filtering, and adding transactions.
 *
 * <p>Traceability: US#3 (Add Transaction) — R2.1–R3.3 | US#9 (Filter History) — R9.1–R9.2</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class TransactionScreen extends SplitPane {

    private final TransactionController ctrl = TransactionController.getInstance();
    private final VBox listArea = new VBox(10);
    private String activeFilter = "ALL";

    /**
     * Constructs the TransactionScreen.
     */
    public TransactionScreen() {
        setStyle("-fx-background-color: " + ThemeManager.BG_PRIMARY + ";");
        setDividerPositions(0.62);

        getItems().addAll(buildListPanel(), buildAddPanel());
    }

    // ── List Panel ────────────────────────────────────────────────────────────

    private ScrollPane buildListPanel() {
        VBox panel = new VBox(16);
        panel.setPadding(new Insets(24));
        panel.setStyle("-fx-background-color: " + ThemeManager.BG_PRIMARY + ";");

        // Summary cards
        HBox summary = new HBox(16);
        summary.getChildren().addAll(
            summaryCard("Total Income", ctrl.getTotalIncome(), ThemeManager.ACCENT_GREEN),
            summaryCard("Total Expense", ctrl.getTotalExpenses(), ThemeManager.ACCENT_RED)
        );

        // Filter chips
        HBox filters = new HBox(10);
        filters.setAlignment(Pos.CENTER_LEFT);
        for (String f : new String[]{"ALL", "INCOME", "EXPENSE"}) {
            Button chip = filterChip(f);
            filters.getChildren().add(chip);
        }

        // Category filter
        ComboBox<String> catFilter = new ComboBox<>();
        catFilter.getItems().add("All Categories");
        catFilter.getItems().addAll(TransactionController.getInstance().getExpenseCategories());
        catFilter.getItems().addAll(TransactionController.getInstance().getIncomeCategories());
        catFilter.setValue("All Categories");
        catFilter.setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                           "-fx-text-fill: white;");
        catFilter.setOnAction(e -> {
            String cat = catFilter.getValue();
            if ("All Categories".equals(cat)) refreshList("ALL");
            else refreshByCat(cat);
        });

        panel.getChildren().addAll(summary, filters, catFilter, listArea);
        refreshList("ALL");

        ScrollPane sp = new ScrollPane(panel);
        sp.setFitToWidth(true);
        sp.setStyle("-fx-background: " + ThemeManager.BG_PRIMARY + ";" +
                    "-fx-background-color: " + ThemeManager.BG_PRIMARY + ";");
        return sp;
    }

    private void refreshList(String filter) {
        activeFilter = filter;
        listArea.getChildren().clear();
        List<Transaction> txs;
        if ("INCOME".equals(filter))        txs = ctrl.filterByType("INCOME");
        else if ("EXPENSE".equals(filter))  txs = ctrl.filterByType("EXPENSE");
        else                                txs = ctrl.getAllTransactions();

        if (txs.isEmpty()) {
            Label none = new Label("No transactions found for this filter.");
            none.setTextFill(Color.web(ThemeManager.TEXT_MUTED));
            listArea.getChildren().add(none);
        } else {
            txs.forEach(t -> listArea.getChildren().add(new TransactionCard(t)));
        }
    }

    private void refreshByCat(String cat) {
        listArea.getChildren().clear();
        List<Transaction> txs = ctrl.filterByCategory(cat);
        if (txs.isEmpty()) {
            Label none = new Label("No transactions found for this filter.");
            none.setTextFill(Color.web(ThemeManager.TEXT_MUTED));
            listArea.getChildren().add(none);
        } else {
            txs.forEach(t -> listArea.getChildren().add(new TransactionCard(t)));
        }
    }

    private Button filterChip(String label) {
        Button b = new Button(label);
        b.setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                   "-fx-text-fill: " + ThemeManager.TEXT_SECONDARY + ";" +
                   "-fx-background-radius: 20;" +
                   "-fx-padding: 6 16;" +
                   "-fx-cursor: hand;");
        b.setOnAction(e -> refreshList(label));
        return b;
    }

    private VBox summaryCard(String label, double value, String color) {
        VBox c = new VBox(4);
        c.setPadding(new Insets(14, 18, 14, 18));
        c.setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                   "-fx-background-radius: 12;");
        HBox.setHgrow(c, Priority.ALWAYS);
        Label lbl = new Label(label);
        lbl.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));
        lbl.setFont(Font.font(12));
        Label val = new Label(String.format("$%,.2f", value));
        val.setTextFill(Color.web(color));
        val.setFont(Font.font("System", FontWeight.BOLD, 18));
        c.getChildren().addAll(lbl, val);
        return c;
    }

    // ── Add Transaction Panel ─────────────────────────────────────────────────

    private ScrollPane buildAddPanel() {
        VBox panel = new VBox(16);
        panel.setPadding(new Insets(24));
        panel.setStyle("-fx-background-color: " + ThemeManager.BG_SECONDARY + ";");

        Label title = new Label("Add Transaction");
        title.setFont(Font.font("System", FontWeight.BOLD, 18));
        title.setTextFill(Color.WHITE);

        // Type toggle
        ToggleGroup typeGroup = new ToggleGroup();
        ToggleButton expBtn = typeToggle("↓ Expense", typeGroup);
        ToggleButton incBtn = typeToggle("↑ Income",  typeGroup);
        expBtn.setSelected(true);
        HBox typeRow = new HBox(8, expBtn, incBtn);

        // Amount
        TextField amountField = inputField("0.00");

        // Category
        ComboBox<String> catBox = new ComboBox<>();
        catBox.getItems().addAll(ctrl.getExpenseCategories());
        catBox.setValue("Food & Dining");
        catBox.setMaxWidth(Double.MAX_VALUE);
        catBox.setStyle("-fx-background-color: " + ThemeManager.BG_INPUT + ";" +
                        "-fx-text-fill: white;");

        typeGroup.selectedToggleProperty().addListener((obs, old, nw) -> {
            catBox.getItems().clear();
            if (nw == expBtn) catBox.getItems().addAll(ctrl.getExpenseCategories());
            else              catBox.getItems().addAll(ctrl.getIncomeCategories());
            catBox.getSelectionModel().selectFirst();
        });

        // Description
        TextField descField = inputField("e.g. Lunch at restaurant");

        // Date
        DatePicker datePicker = new DatePicker(LocalDate.now());
        datePicker.setMaxWidth(Double.MAX_VALUE);
        datePicker.setStyle("-fx-background-color: " + ThemeManager.BG_INPUT + ";");

        // Payment method
        ComboBox<String> payBox = new ComboBox<>();
        payBox.getItems().addAll("Cash", "Credit Card", "Debit Card", "Bank Transfer", "Other");
        payBox.setValue("Cash");
        payBox.setMaxWidth(Double.MAX_VALUE);
        payBox.setStyle("-fx-background-color: " + ThemeManager.BG_INPUT + ";" +
                        "-fx-text-fill: white;");

        // Note
        TextField noteField = inputField("Add a note (optional)");

        // Error label
        Label errorLbl = new Label();
        errorLbl.setTextFill(Color.web(ThemeManager.ACCENT_RED));
        errorLbl.setWrapText(true);

        // Save button
        Button saveBtn = new Button("💾 Save Transaction");
        saveBtn.setMaxWidth(Double.MAX_VALUE);
        saveBtn.setPrefHeight(46);
        saveBtn.setStyle("-fx-background-color: " + ThemeManager.ACCENT_BLUE + ";" +
                         "-fx-text-fill: white;" +
                         "-fx-font-weight: bold;" +
                         "-fx-background-radius: 12;" +
                         "-fx-cursor: hand;" +
                         "-fx-font-size: 14px;");

        saveBtn.setOnAction(e -> {
            errorLbl.setText("");
            try {
                double amount = Validation.validateAmount(amountField.getText());
                String type = (expBtn.isSelected()) ? "EXPENSE" : "INCOME";
                String date = datePicker.getValue()
                        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                ctrl.addTransaction(type, amount, catBox.getValue(),
                        descField.getText(), payBox.getValue(), date);
                AlertUtil.showSuccess("Success", "Transaction saved successfully!");
                amountField.setText("");
                descField.setText("");
                noteField.setText("");
                refreshList(activeFilter);
            } catch (Exception ex) {
                errorLbl.setText(ex.getMessage());
            }
        });

        panel.getChildren().addAll(
            title, fieldLabel("TYPE"), typeRow,
            fieldLabel("AMOUNT"), amountField,
            fieldLabel("CATEGORY"), catBox,
            fieldLabel("DESCRIPTION"), descField,
            fieldLabel("DATE"), datePicker,
            fieldLabel("PAYMENT METHOD"), payBox,
            fieldLabel("NOTE (OPTIONAL)"), noteField,
            errorLbl, saveBtn);

        ScrollPane sp = new ScrollPane(panel);
        sp.setFitToWidth(true);
        sp.setStyle("-fx-background: " + ThemeManager.BG_SECONDARY + ";" +
                    "-fx-background-color: " + ThemeManager.BG_SECONDARY + ";");
        return sp;
    }

    private TextField inputField(String prompt) {
        TextField f = new TextField();
        f.setPromptText(prompt);
        f.setMaxWidth(Double.MAX_VALUE);
        f.setStyle("-fx-background-color: " + ThemeManager.BG_INPUT + ";" +
                   "-fx-text-fill: white;" +
                   "-fx-prompt-text-fill: " + ThemeManager.TEXT_MUTED + ";" +
                   "-fx-background-radius: 10;" +
                   "-fx-padding: 10 14;" +
                   "-fx-font-size: 13px;");
        return f;
    }

    private ToggleButton typeToggle(String text, ToggleGroup group) {
        ToggleButton b = new ToggleButton(text);
        b.setToggleGroup(group);
        b.setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                   "-fx-text-fill: " + ThemeManager.TEXT_SECONDARY + ";" +
                   "-fx-background-radius: 10;" +
                   "-fx-cursor: hand;" +
                   "-fx-padding: 8 20;");
        b.selectedProperty().addListener((obs, o, selected) -> {
            if (selected) b.setStyle("-fx-background-color: " + ThemeManager.ACCENT_BLUE + ";" +
                   "-fx-text-fill: white;" +
                   "-fx-background-radius: 10;" +
                   "-fx-cursor: hand;" +
                   "-fx-padding: 8 20;");
            else b.setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                   "-fx-text-fill: " + ThemeManager.TEXT_SECONDARY + ";" +
                   "-fx-background-radius: 10;" +
                   "-fx-cursor: hand;" +
                   "-fx-padding: 8 20;");
        });
        return b;
    }

    private Label fieldLabel(String text) {
        Label l = new Label(text);
        l.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));
        l.setFont(Font.font("System", FontWeight.BOLD, 11));
        return l;
    }
}