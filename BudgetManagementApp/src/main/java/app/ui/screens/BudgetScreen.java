package app.ui.screens;

import app.controllers.BudgetController;
import app.models.Budget;
import app.ui.components.BudgetCard;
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
 * Screen for creating and viewing monthly budgets.
 *
 * <p>Traceability: US#4 (Create/Edit Budget), US#5 (Budget Alert) — R5.1–R6.3</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class BudgetScreen extends SplitPane {

    private final BudgetController ctrl = BudgetController.getInstance();
    private final VBox listArea = new VBox(12);

    /**
     * Constructs the BudgetScreen.
     */
    public BudgetScreen() {
        setStyle("-fx-background-color: " + ThemeManager.BG_PRIMARY + ";");
        setDividerPositions(0.60);
        getItems().addAll(buildListPanel(), buildCreatePanel());
    }

    private ScrollPane buildListPanel() {
        VBox panel = new VBox(16);
        panel.setPadding(new Insets(24));
        panel.setStyle("-fx-background-color: " + ThemeManager.BG_PRIMARY + ";");

        Label header = sectionHeader("Your Budgets");
        panel.getChildren().addAll(header, listArea);
        refreshList();

        ScrollPane sp = new ScrollPane(panel);
        sp.setFitToWidth(true);
        sp.setStyle("-fx-background: " + ThemeManager.BG_PRIMARY + ";" +
                    "-fx-background-color: " + ThemeManager.BG_PRIMARY + ";");
        return sp;
    }

    private void refreshList() {
        listArea.getChildren().clear();
        List<Budget> budgets = ctrl.getAllBudgets();
        if (budgets.isEmpty()) {
            Label none = new Label("No budgets yet. Create your first budget →");
            none.setTextFill(Color.web(ThemeManager.TEXT_MUTED));
            listArea.getChildren().add(none);
        } else {
            budgets.forEach(b -> listArea.getChildren().add(
                new BudgetCard(b, id -> { ctrl.deleteBudget(id); refreshList(); })));
        }
    }

    private ScrollPane buildCreatePanel() {
        VBox panel = new VBox(16);
        panel.setPadding(new Insets(24));
        panel.setStyle("-fx-background-color: " + ThemeManager.BG_SECONDARY + ";");

        Label title = sectionHeader("Create Budget");

        ComboBox<String> catBox = new ComboBox<>();
        catBox.getItems().addAll(
            "Food & Dining","Transportation","Bills & Utilities",
            "Entertainment","Groceries","Healthcare","Shopping",
            "Education","Travel","Other");
        catBox.setValue("Food & Dining");
        catBox.setMaxWidth(Double.MAX_VALUE);
        catBox.setStyle("-fx-background-color: " + ThemeManager.BG_INPUT + ";" +
                        "-fx-text-fill: white;");

        TextField amtField = inputField("Enter amount (EGP / USD)");

        DatePicker startPicker = new DatePicker(LocalDate.now().withDayOfMonth(1));
        startPicker.setMaxWidth(Double.MAX_VALUE);

        DatePicker endPicker   = new DatePicker(
            LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth()));
        endPicker.setMaxWidth(Double.MAX_VALUE);

        ToggleGroup alertGroup = new ToggleGroup();
        ToggleButton pct80  = alertToggle("80%", alertGroup);
        ToggleButton pct100 = alertToggle("100%", alertGroup);
        pct80.setSelected(true);
        HBox alertRow = new HBox(10, pct80, pct100);

        Label errorLbl = new Label();
        errorLbl.setTextFill(Color.web(ThemeManager.ACCENT_RED));
        errorLbl.setWrapText(true);

        Button createBtn = primaryButton("Create Budget");
        createBtn.setOnAction(e -> {
            errorLbl.setText("");
            try {
                double limit = Validation.validateAmount(amtField.getText());
                String start = startPicker.getValue()
                        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                String end   = endPicker.getValue()
                        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                int threshold = pct80.isSelected() ? 80 : 100;
                ctrl.createBudget(catBox.getValue(), limit, start, end, threshold);
                AlertUtil.showSuccess("Budget Created",
                    "Budget for " + catBox.getValue() + " created successfully!");
                amtField.setText("");
                refreshList();
            } catch (Exception ex) {
                errorLbl.setText(ex.getMessage());
            }
        });

        panel.getChildren().addAll(
            title,
            fieldLabel("CATEGORY"), catBox,
            fieldLabel("BUDGET AMOUNT"), amtField,
            fieldLabel("START DATE"), startPicker,
            fieldLabel("END DATE"), endPicker,
            fieldLabel("ALERT ME WHEN"), alertRow,
            errorLbl, createBtn);

        ScrollPane sp = new ScrollPane(panel);
        sp.setFitToWidth(true);
        sp.setStyle("-fx-background: " + ThemeManager.BG_SECONDARY + ";" +
                    "-fx-background-color: " + ThemeManager.BG_SECONDARY + ";");
        return sp;
    }

    private Label sectionHeader(String t) {
        Label l = new Label(t);
        l.setFont(Font.font("System", FontWeight.BOLD, 18));
        l.setTextFill(Color.WHITE);
        return l;
    }

    private Label fieldLabel(String t) {
        Label l = new Label(t);
        l.setFont(Font.font("System", FontWeight.BOLD, 11));
        l.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));
        return l;
    }

    private TextField inputField(String prompt) {
        TextField f = new TextField();
        f.setPromptText(prompt);
        f.setMaxWidth(Double.MAX_VALUE);
        f.setStyle("-fx-background-color: " + ThemeManager.BG_INPUT + ";" +
                   "-fx-text-fill: white;" +
                   "-fx-prompt-text-fill: " + ThemeManager.TEXT_MUTED + ";" +
                   "-fx-background-radius: 10;" +
                   "-fx-padding: 10 14;");
        return f;
    }

    private ToggleButton alertToggle(String text, ToggleGroup group) {
        ToggleButton b = new ToggleButton(text + " reached");
        b.setToggleGroup(group);
        b.setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                   "-fx-text-fill: " + ThemeManager.TEXT_SECONDARY + ";" +
                   "-fx-background-radius: 10;" +
                   "-fx-cursor: hand; -fx-padding: 8 16;");
        b.selectedProperty().addListener((obs, o, sel) -> {
            if (sel) b.setStyle("-fx-background-color: " + ThemeManager.ACCENT_BLUE + ";" +
                    "-fx-text-fill: white; -fx-background-radius: 10; -fx-cursor: hand; -fx-padding: 8 16;");
            else     b.setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                    "-fx-text-fill: " + ThemeManager.TEXT_SECONDARY + "; -fx-background-radius: 10; -fx-cursor: hand; -fx-padding: 8 16;");
        });
        return b;
    }

    private Button primaryButton(String text) {
        Button b = new Button(text);
        b.setMaxWidth(Double.MAX_VALUE);
        b.setPrefHeight(46);
        b.setStyle("-fx-background-color: " + ThemeManager.ACCENT_BLUE + ";" +
                   "-fx-text-fill: white; -fx-font-weight: bold;" +
                   "-fx-background-radius: 12; -fx-cursor: hand; -fx-font-size: 14px;");
        return b;
    }
}