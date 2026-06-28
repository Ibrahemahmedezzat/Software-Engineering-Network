package app.controllers;

import app.models.User;
import app.services.UserService;
import app.ui.layouts.AuthLayout;
import app.ui.layouts.MainLayout;
import app.utils.SceneManager;

/**
 * Controller bridging UI authentication screens and UserService.
 *
 * <p>Traceability: US#1 (Sign-Up), US#2 (Login), US#8 (Edit Profile)</p>
 *
 * <p>SOLID — SRP: Handles only user-related UI-to-service coordination.</p>
 * <p>SOLID — DIP: Depends on UserService abstraction, not concrete implementation.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class UserController {

    private static UserController instance;

    /** @return shared UserController instance */
    public static UserController getInstance() {
        if (instance == null) instance = new UserController();
        return instance;
    }

    private final UserService userService = UserService.getInstance();

    private UserController() {}

    /**
     * Handles user registration from RegisterScreen.
     *
     * <p>Traceability: US#1 Normal Scenario steps 3–6.</p>
     *
     * @param fullName        full name input
     * @param email           email input
     * @param password        password input
     * @param confirmPassword confirmation input
     * @throws IllegalArgumentException on validation failure
     */
    public void register(String fullName, String email,
                         String password, String confirmPassword) {
        if (!password.equals(confirmPassword))
            throw new IllegalArgumentException("Passwords do not match.");
        User user = userService.register(fullName, email, password);
        // Auto-login after register and navigate to main app
        userService.login(email, password);
        SceneManager.navigateTo(new MainLayout());
    }

    /**
     * Handles login from LoginScreen.
     *
     * <p>Traceability: US#2 Normal Scenario steps 3–5.</p>
     *
     * @param email    email input
     * @param password password input
     * @throws IllegalArgumentException on invalid credentials
     */
    public void login(String email, String password) {
        userService.login(email, password);
        SceneManager.navigateTo(new MainLayout());
    }

    /**
     * Logs out current user and returns to auth screen.
     */
    public void logout() {
        userService.logout();
        SceneManager.navigateTo(new AuthLayout());
    }

    /**
     * Updates current user's profile settings.
     *
     * <p>Traceability: US#8 Normal Scenario.</p>
     *
     * @param fullName             new name
     * @param currency             new currency
     * @param language             new language
     * @param notificationsEnabled notification toggle
     */
    public void updateProfile(String fullName, String currency,
                               String language, boolean notificationsEnabled) {
        userService.updateProfile(fullName, currency, language, notificationsEnabled);
    }

    /**
     * Returns the currently logged-in user.
     *
     * @return current User
     */
    public User getCurrentUser() {
        return userService.getCurrentUser();
    }
}