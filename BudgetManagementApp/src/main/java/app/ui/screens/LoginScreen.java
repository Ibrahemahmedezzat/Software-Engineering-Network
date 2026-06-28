package app.ui.screens;

import app.controllers.UserController;
import app.ui.layouts.AuthLayout;
import app.utils.AlertUtil;
import app.utils.ThemeManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

/**
 * Login screen UI — allows registered users to authenticate.
 *
 * <p>Traceability: US#2 (Login) — Normal and Exceptional Scenarios.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class LoginScreen extends VBox {

    private final AuthLayout authLayout;

    /**
     * Constructs the LoginScreen.
     *
     * @param authLayout reference to switch to register screen
     */
    public LoginScreen(AuthLayout authLayout) {
        this.authLayout = authLayout;
        setAlignment(Pos.CENTER);
        setSpacing(18);
        setPadding(new Insets(40, 40, 40, 40));
        setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                 "-fx-background-radius: 20;");
        setMaxWidth(400);

        buildUI();
    }

    private void buildUI() {
        // Header
        Label title = new Label("Welcome Back 👋");
        title.setFont(Font.font("System", FontWeight.BOLD, 24));
        title.setTextFill(Color.WHITE);

        Label sub = new Label("Sign in to manage your finances");
        sub.setFont(Font.font(14));
        sub.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));

        // Email field
        Label emailLabel = fieldLabel("EMAIL");
        TextField emailField = styledField("your@email.com");

        // Password field
        Label passLabel = fieldLabel("PASSWORD");
        PasswordField passField = new PasswordField();
        passField.setPromptText("••••••••");
        styleInput(passField);

        // Error label
        Label errorLabel = new Label();
        errorLabel.setTextFill(Color.web(ThemeManager.ACCENT_RED));
        errorLabel.setFont(Font.font(13));
        errorLabel.setWrapText(true);

        // Login button
        Button loginBtn = primaryButton("Log In");
        loginBtn.setOnAction(e -> {
            errorLabel.setText("");
            try {
                UserController.getInstance().login(
                    emailField.getText(), passField.getText());
            } catch (Exception ex) {
                errorLabel.setText(ex.getMessage());
            }
        });

        // Switch to register
        Hyperlink registerLink = new Hyperlink("Don't have an account? Sign Up");
        registerLink.setTextFill(Color.web(ThemeManager.ACCENT_BLUE));
        registerLink.setOnAction(e -> authLayout.showRegister());

        getChildren().addAll(title, sub, emailLabel, emailField,
                passLabel, passField, errorLabel, loginBtn, registerLink);
    }

    private Label fieldLabel(String text) {
        Label l = new Label(text);
        l.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));
        l.setFont(Font.font("System", FontWeight.BOLD, 11));
        return l;
    }

    private TextField styledField(String prompt) {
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
                   "-fx-padding: 12 16 12 16;" +
                   "-fx-font-size: 14px;");
        c.setPrefHeight(44);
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