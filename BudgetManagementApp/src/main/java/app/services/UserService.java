package app.services;

import app.data.FileDatabase;
import app.models.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Service class handling all user-related business logic.
 *
 * <p>Traceability: US#1 (Sign-Up) — R1.1–R1.5 | US#2 (Login) — R1.2–R1.5 | US#8 (Edit Profile)</p>
 *
 * <p>SOLID — SRP: Only handles user registration, authentication, and profile management.</p>
 * <p>SOLID — DIP: Depends on FileDatabase abstraction, not on file format details.</p>
 *
 * <p>Design Pattern — <b>Singleton</b>: One service instance shared across controllers.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class UserService {

    // ── Singleton ─────────────────────────────────────────────────────────────

    private static UserService instance;

    /**
     * Returns the singleton UserService instance.
     * @return shared UserService
     */
    public static UserService getInstance() {
        if (instance == null) instance = new UserService();
        return instance;
    }

    private final FileDatabase db = FileDatabase.getInstance();

    /** Currently logged-in user (null if not authenticated). */
    private User currentUser;

    private UserService() {}

    // ── Authentication ────────────────────────────────────────────────────────

    /**
     * Registers a new user account after validating all fields.
     *
     * <p>Traceability: US#1 Normal Scenario steps 3–6.</p>
     *
     * @param fullName user's full name
     * @param email    unique email address
     * @param password plain-text password (will be hashed)
     * @return the created User object
     * @throws IllegalArgumentException if any field is invalid or email already exists
     */
    public User register(String fullName, String email, String password) {
        validateFullName(fullName);
        validateEmail(email);
        validatePassword(password);

        if (findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("An account with this email already exists.");
        }

        String id = UUID.randomUUID().toString();
        String hashed = hashPassword(password);
        User user = new User(id, fullName.trim(), email.trim().toLowerCase(), hashed);

        db.getUsers().add(user);
        db.saveUsers();
        return user;
    }

    /**
     * Authenticates a user with email and password.
     *
     * <p>Traceability: US#2 Normal Scenario steps 3–5.</p>
     *
     * @param email    user's email
     * @param password plain-text password
     * @return authenticated User
     * @throws IllegalArgumentException if credentials are invalid
     */
    public User login(String email, String password) {
        String hashed = hashPassword(password);
        Optional<User> found = db.getUsers().stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email.trim())
                          && u.getPassword().equals(hashed))
                .findFirst();

        if (found.isEmpty()) {
            throw new IllegalArgumentException("Invalid email or password. Please try again.");
        }

        currentUser = found.get();
        return currentUser;
    }

    /**
     * Logs out the current user by clearing the session.
     */
    public void logout() {
        currentUser = null;
    }

    /**
     * Returns the currently authenticated user.
     *
     * @return current user or null if not logged in
     */
    public User getCurrentUser() {
        return currentUser;
    }

    // ── Profile Management ────────────────────────────────────────────────────

    /**
     * Updates the profile of the currently logged-in user.
     *
     * <p>Traceability: US#8 (Edit Profile and Settings) — Normal Scenario steps 4–9.</p>
     *
     * @param fullName new full name
     * @param currency new currency code (e.g., "USD")
     * @param language new language preference
     * @param notificationsEnabled notification preference
     */
    public void updateProfile(String fullName, String currency,
                               String language, boolean notificationsEnabled) {
        if (currentUser == null) throw new IllegalStateException("No user logged in.");
        currentUser.setFullName(fullName.trim());
        currentUser.setCurrency(currency);
        currentUser.setLanguage(language);
        currentUser.setNotificationsEnabled(notificationsEnabled);
        db.saveUsers();
    }

    /**
     * Changes the current user's password.
     *
     * @param newPassword new plain-text password
     */
    public void changePassword(String newPassword) {
        validatePassword(newPassword);
        currentUser.setPassword(hashPassword(newPassword));
        db.saveUsers();
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    /**
     * Finds a user by email address.
     *
     * @param email email to search for
     * @return Optional containing user if found
     */
    private Optional<User> findByEmail(String email) {
        return db.getUsers().stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email.trim()))
                .findFirst();
    }

    /**
     * Simple hash function for passwords.
     * In production, bcrypt should be used (R-Security NFR).
     *
     * @param password plain-text password
     * @return hashed string
     */
    private String hashPassword(String password) {
        return String.valueOf(password.hashCode());
    }

    // ── Validation ────────────────────────────────────────────────────────────

    private void validateFullName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Full name must not be empty.");
        if (name.trim().length() > 100)
            throw new IllegalArgumentException("Full name must be less than 100 characters.");
    }

    private void validateEmail(String email) {
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            throw new IllegalArgumentException("Please enter a valid email address.");
        if (email.length() > 100)
            throw new IllegalArgumentException("Email must be less than 100 characters.");
    }

    private void validatePassword(String password) {
        if (password == null || password.length() < 8)
            throw new IllegalArgumentException("Password must be at least 8 characters.");
        if (!password.matches(".*[A-Z].*"))
            throw new IllegalArgumentException("Password must include an uppercase letter.");
        if (!password.matches(".*[0-9].*"))
            throw new IllegalArgumentException("Password must include a number.");
        if (!password.matches(".*[^a-zA-Z0-9].*"))
            throw new IllegalArgumentException("Password must include a special character.");
    }

    /**
     * Returns all registered users (admin use).
     * @return list of all users
     */
    public List<User> getAllUsers() {
        return db.getUsers();
    }
}