package app.ui.screens;

import app.controllers.GoalController;
import app.models.Goal;
import app.ui.components.GoalCard;
import app.utils.AlertUtil;
import app.utils.ThemeManager;
import app.utils.Validation;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Screen for setting and tracking financial savings goals.
 *
 * <p>Traceability: US#6 (Set and Track Financial Goals) — R8.1, R8.2</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class GoalScreen extends SplitPane {

    private final GoalController ctrl = GoalController.getInstance();
    private final VBox listArea = new VBox(12);

    /**
     * Constructs the GoalScreen.
     */
    public GoalScreen() {
        setStyle("-fx-background-color: " + ThemeManager.BG_PRIMARY + ";");
        setDividerPositions(0.60);
        getItems().addAll(buildListPanel(), buildCreatePanel());
    }

    private ScrollPane buildListPanel() {
        VBox panel = new VBox(16);
        panel.setPadding(new Insets(24));
        panel.setStyle("-fx-background-color: " + ThemeManager.BG_PRIMARY + ";");

        Label header = sectionHeader("Financial Goals 🎯");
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
        List<Goal> goals = ctrl.getAllGoals();
        if (goals.isEmpty()) {
            Label none = new Label("No goals yet. Create your first savings goal →");
            none.setTextFill(Color.web(ThemeManager.TEXT_MUTED));
            listArea.getChildren().add(none);
        } else {
            goals.forEach(g -> listArea.getChildren().add(
                new GoalCard(g,
                    (id, amt) -> { ctrl.contribute(id, amt); refreshList(); },
                    id -> { ctrl.deleteGoal(id); refreshList(); })));
        }
    }

    private ScrollPane buildCreatePanel() {
        VBox panel = new VBox(16);
        panel.setPadding(new Insets(24));
        panel.setStyle("-fx-background-color: " + ThemeManager.BG_SECONDARY + ";");

        Label title = sectionHeader("Create Goal");

        TextField nameField   = inputField("e.g. Summer Vacation");
        TextField targetField = inputField("Target amount");
        TextField initField   = inputField("Already saved (optional)");

        DatePicker deadline = new DatePicker(LocalDate.now().plusMonths(6));
        deadline.setMaxWidth(Double.MAX_VALUE);

        Label errorLbl = new Label();
        errorLbl.setTextFill(Color.web(ThemeManager.ACCENT_RED));
        errorLbl.setWrapText(true);

        Button createBtn = primaryButton("🎯 Create Goal");
        createBtn.setOnAction(e -> {
            errorLbl.setText("");
            try {
                Validation.requireNonBlank(nameField.getText(), "Goal name");
                double target = Validation.validateAmount(targetField.getText());
                double init   = initField.getText().isBlank() ? 0 :
                        Validation.validateAmount(initField.getText());
                String dl = deadline.getValue()
                        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                ctrl.createGoal(nameField.getText(), target, init, dl);
                AlertUtil.showSuccess("Goal Created",
                    "Your goal \"" + nameField.getText() + "\" has been created!");
                nameField.setText("");
                targetField.setText("");
                initField.setText("");
                refreshList();
            } catch (Exception ex) {
                errorLbl.setText(ex.getMessage());
            }
        });

        panel.getChildren().addAll(
            title,
            fieldLabel("GOAL NAME"), nameField,
            fieldLabel("TARGET AMOUNT"), targetField,
            fieldLabel("INITIAL SAVINGS (OPTIONAL)"), initField,
            fieldLabel("DEADLINE"), deadline,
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
                   "-fx-text-fill: white; -fx-prompt-text-fill: " + ThemeManager.TEXT_MUTED + ";" +
                   "-fx-background-radius: 10; -fx-padding: 10 14;");
        return f;
    }

    private Button primaryButton(String text) {
        Button b = new Button(text);
        b.setMaxWidth(Double.MAX_VALUE);
        b.setPrefHeight(46);
        b.setStyle("-fx-background-color: " + ThemeManager.ACCENT_GREEN + ";" +
                   "-fx-text-fill: white; -fx-font-weight: bold;" +
                   "-fx-background-radius: 12; -fx-cursor: hand; -fx-font-size: 14px;");
        return b;
    }
}