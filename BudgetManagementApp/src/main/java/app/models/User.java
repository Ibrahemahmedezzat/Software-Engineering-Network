package app.models;

/**
 * Represents a registered user of the budgeting system.
 *
 * <p>Traceability: US#1 (Sign-Up), US#2 (Login), US#8 (Edit Profile) — R1.1, R1.2</p>
 *
 * <p>SOLID — SRP: This class only holds user data, no business logic.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class User {

    /** Unique identifier for the user. */
    private String id;

    /** Full display name of the user. Max 100 characters. */
    private String fullName;

    /** Unique email address used for login. */
    private String email;

    /** Hashed password for secure storage. */
    private String password;

    /** Preferred currency code (e.g., USD, EGP, EUR). */
    private String currency;

    /** Preferred language (e.g., English, Arabic). */
    private String language;

    /** Whether budget alert notifications are enabled. */
    private boolean notificationsEnabled;

    /** Account creation timestamp (epoch millis). */
    private long createdAt;

    /**
     * Default constructor required for JSON deserialization.
     */
    public User() {}

    /**
     * Constructs a new User with core registration fields.
     *
     * @param id       unique user ID
     * @param fullName user's full name
     * @param email    user's email address
     * @param password hashed password
     */
    public User(String id, String fullName, String email, String password) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.currency = "USD";
        this.language = "English";
        this.notificationsEnabled = true;
        this.createdAt = System.currentTimeMillis();
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    /** @return the user's unique ID */
    public String getId() { return id; }

    /** @return the user's full name */
    public String getFullName() { return fullName; }

    /** @return the user's email */
    public String getEmail() { return email; }

    /** @return the hashed password */
    public String getPassword() { return password; }

    /** @return preferred currency code */
    public String getCurrency() { return currency; }

    /** @return preferred language */
    public String getLanguage() { return language; }

    /** @return true if notifications are enabled */
    public boolean isNotificationsEnabled() { return notificationsEnabled; }

    /** @return account creation timestamp */
    public long getCreatedAt() { return createdAt; }

    // ── Setters ──────────────────────────────────────────────────────────────

    /** @param fullName updated full name */
    public void setFullName(String fullName) { this.fullName = fullName; }

    /** @param email updated email */
    public void setEmail(String email) { this.email = email; }

    /** @param password updated hashed password */
    public void setPassword(String password) { this.password = password; }

    /** @param currency preferred currency code */
    public void setCurrency(String currency) { this.currency = currency; }

    /** @param language preferred language */
    public void setLanguage(String language) { this.language = language; }

    /** @param notificationsEnabled notification preference */
    public void setNotificationsEnabled(boolean notificationsEnabled) {
        this.notificationsEnabled = notificationsEnabled;
    }
}