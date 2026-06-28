package app.ui.screens;

import app.controllers.UserController;
import app.models.User;
import app.utils.AlertUtil;
import app.utils.ThemeManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

/**
 * Settings/Profile screen allowing users to update preferences.
 *
 * <p>Traceability: US#8 (Edit Profile and Settings) — Normal Scenario.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class SettingsScreen extends ScrollPane {

    private final UserController ctrl = UserController.getInstance();

    /**
     * Constructs the SettingsScreen.
     */
    public SettingsScreen() {
        setFitToWidth(true);
        setStyle("-fx-background: " + ThemeManager.BG_PRIMARY + ";" +
                 "-fx-background-color: " + ThemeManager.BG_PRIMARY + ";");

        User user = ctrl.getCurrentUser();

        VBox content = new VBox(24);
        content.setPadding(new Insets(28));
        content.setMaxWidth(600);

        // Profile avatar
        Label avatar = new Label(String.valueOf(user.getFullName().charAt(0)).toUpperCase());
        avatar.setFont(Font.font("System", FontWeight.BOLD, 32));
        avatar.setTextFill(Color.WHITE);
        avatar.setStyle("-fx-background-color: " + ThemeManager.ACCENT_BLUE + ";" +
                        "-fx-background-radius: 50; -fx-padding: 20;");
        avatar.setMinWidth(70); avatar.setMinHeight(70);
        avatar.setAlignment(Pos.CENTER);

        Label nameLbl = new Label(user.getFullName());
        nameLbl.setFont(Font.font("System", FontWeight.BOLD, 20));
        nameLbl.setTextFill(Color.WHITE);

        Label emailLbl = new Label(user.getEmail());
        emailLbl.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));

        VBox profileHeader = new VBox(6, avatar, nameLbl, emailLbl);
        profileHeader.setAlignment(Pos.CENTER_LEFT);

        // Edit fields
        VBox editSection = new VBox(14);
        editSection.setStyle("-fx-background-color: " + ThemeManager.BG_CARD + ";" +
                             "-fx-background-radius: 16; -fx-padding: 20;");

        Label editTitle = sectionHeader("Edit Profile");

        TextField nameField = inputField(user.getFullName());

        ComboBox<String> currencyBox = new ComboBox<>();
        currencyBox.getItems().addAll("USD", "EGP", "EUR", "GBP", "SAR");
        currencyBox.setValue(user.getCurrency() != null ? user.getCurrency() : "USD");
        currencyBox.setMaxWidth(Double.MAX_VALUE);
        currencyBox.setStyle("-fx-background-color: " + ThemeManager.BG_INPUT + ";" +
                             "-fx-text-fill: white;");

        ComboBox<String> langBox = new ComboBox<>();
        langBox.getItems().addAll("English", "Arabic");
        langBox.setValue(user.getLanguage() != null ? user.getLanguage() : "English");
        langBox.setMaxWidth(Double.MAX_VALUE);
        langBox.setStyle("-fx-background-color: " + ThemeManager.BG_INPUT + ";" +
                         "-fx-text-fill: white;");

        CheckBox notifCheck = new CheckBox("Enable budget & goal notifications");
        notifCheck.setSelected(user.isNotificationsEnabled());
        notifCheck.setTextFill(Color.WHITE);
        notifCheck.setStyle("-fx-font-size: 13px;");

        Button saveBtn = primaryButton("💾 Save Changes");
        saveBtn.setOnAction(e -> {
            ctrl.updateProfile(nameField.getText(),
                    currencyBox.getValue(), langBox.getValue(),
                    notifCheck.isSelected());
            AlertUtil.showSuccess("Profile Updated", "Your settings have been saved.");
        });

        editSection.getChildren().addAll(
            editTitle,
            fieldLabel("DISPLAY NAME"), nameField,
            fieldLabel("CURRENCY"), currencyBox,
            fieldLabel("LANGUAGE"), langBox,
            fieldLabel("NOTIFICATIONS"), notifCheck,
            saveBtn);

        // Logout
        Button logoutBtn = new Button("⏻  Log Out");
        logoutBtn.setMaxWidth(Double.MAX_VALUE);
        logoutBtn.setPrefHeight(44);
        logoutBtn.setStyle("-fx-background-color: " + ThemeManager.ACCENT_RED + "22;" +
                           "-fx-text-fill: " + ThemeManager.ACCENT_RED + ";" +
                           "-fx-font-weight: bold; -fx-background-radius: 12;" +
                           "-fx-cursor: hand; -fx-font-size: 14px;");
        logoutBtn.setOnAction(e -> {
            if (AlertUtil.showConfirmation("Logout", "Are you sure you want to log out?"))
                ctrl.logout();
        });

        content.getChildren().addAll(profileHeader, editSection, logoutBtn);
        setContent(content);
    }

    private Label sectionHeader(String t) {
        Label l = new Label(t);
        l.setFont(Font.font("System", FontWeight.BOLD, 17));
        l.setTextFill(Color.WHITE);
        return l;
    }

    private Label fieldLabel(String t) {
        Label l = new Label(t);
        l.setFont(Font.font("System", FontWeight.BOLD, 11));
        l.setTextFill(Color.web(ThemeManager.TEXT_SECONDARY));
        return l;
    }

    private TextField inputField(String value) {
        TextField f = new TextField(value);
        f.setMaxWidth(Double.MAX_VALUE);
        f.setStyle("-fx-background-color: " + ThemeManager.BG_INPUT + ";" +
                   "-fx-text-fill: white; -fx-background-radius: 10; -fx-padding: 10 14;");
        return f;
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