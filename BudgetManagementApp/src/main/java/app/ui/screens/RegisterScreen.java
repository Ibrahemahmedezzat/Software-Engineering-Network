package app.ui.screens;

import app.controllers.UserController;
import app.ui.layouts.AuthLayout;
import app.utils.ThemeManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

/**
 * Registration screen for creating a new user account.
 *
 * <p>Traceability: US#1 (User Sign-Up) — Normal and Exceptional Scenarios.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class RegisterScreen extends VBox {

    private final AuthLayout authLayout;

    /**
     * Constructs the RegisterScreen.
     *
     * @param authLayout reference to switch back to login
     */
    public RegisterScreen(AuthLayout authLayout) {
        this.authLayout = authLayout;
        setAlignment(Pos.CENTER);
        setSpacing(14);
        setPadding(new Insets(36, 40, 36, 40));
        setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                 "-fx-background-radius: 20;");
        setMaxWidth(420);
        buildUI();
    }

    private void buildUI() {
        Label title = new Label("Create Account ✨");
        title.setFont(Font.font("System", FontWeight.BOLD, 22));
        title.setTextFill(Color.WHITE);

        Label sub = new Label("Start your financial journey");
        sub.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));

        TextField nameField   = styledField("Full Name", "John Doe");
        TextField emailField  = styledField("EMAIL", "john@email.com");
        PasswordField passField    = new PasswordField();
        passField.setPromptText("Min 8 chars, uppercase, number, special");
        styleInput(passField);

        PasswordField confirmField = new PasswordField();
        confirmField.setPromptText("Confirm password");
        styleInput(confirmField);

        Label errorLabel = new Label();
        errorLabel.setTextFill(Color.web(ThemeManager.ACCENT_RED));
        errorLabel.setWrapText(true);
        errorLabel.setFont(Font.font(13));

        Button createBtn = primaryButton("Create Account");
        createBtn.setOnAction(e -> {
            errorLabel.setText("");
            try {
                UserController.getInstance().register(
                    nameField.getText(), emailField.getText(),
                    passField.getText(), confirmField.getText());
            } catch (Exception ex) {
                errorLabel.setText(ex.getMessage());
            }
        });

        Hyperlink loginLink = new Hyperlink("Already have an account? Log In");
        loginLink.setTextFill(Color.web(ThemeManager.ACCENT_BLUE));
        loginLink.setOnAction(e -> authLayout.showLogin());

        getChildren().addAll(title, sub,
                fieldLabel("FULL NAME"), nameField,
                fieldLabel("EMAIL"), emailField,
                fieldLabel("PASSWORD"), passField,
                fieldLabel("CONFIRM PASSWORD"), confirmField,
                errorLabel, createBtn, loginLink);
    }

    private Label fieldLabel(String text) {
        Label l = new Label(text);
        l.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));
        l.setFont(Font.font("System", FontWeight.BOLD, 11));
        return l;
    }

    private TextField styledField(String label, String prompt) {
        TextField f = new TextField();
        f.setPromptText(prompt);
        styleInput(f);
        return f;
    }

    private void styleInput(Control c) {
        c.setStyle("-fx-background-color: " + ThemeManager.BG_INPUT + ";" +
                   "-fx-text-fill: white;" +
                   "-fx-prompt-text-fill: " + ThemeManager.TEXT_MUTED + ";" +
                   "-fx-background-radius: 10;" +
                   "-fx-padding: 10 16;" +
                   "-fx-font-size: 13px;");
        c.setPrefHeight(42);
        c.setMaxWidth(Double.MAX_VALUE);
    }

    private Button primaryButton(String text) {
        Button b = new Button(text);
        b.setMaxWidth(Double.MAX_VALUE);
        b.setPrefHeight(46);
        b.setStyle("-fx-background-color: " + ThemeManager.ACCENT_BLUE + ";" +
                   "-fx-text-fill: white;" +
                   "-fx-font-size: 15px;" +
                   "-fx-font-weight: bold;" +
                   "-fx-background-radius: 12;" +
                   "-fx-cursor: hand;");
        return b;
    }
}