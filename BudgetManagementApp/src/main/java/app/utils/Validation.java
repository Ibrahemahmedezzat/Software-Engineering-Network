package app.utils;

/**
 * Utility class providing static input validation methods used across the UI layer.
 *
 * <p>SOLID — SRP: Only responsible for input validation logic.</p>
 * <p>SOLID — DRY: Centralizes validation so screens don't duplicate checks.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class Validation {

    private Validation() {}

    /**
     * Validates that a string is not null or blank.
     *
     * @param value the string to check
     * @param fieldName name shown in the error message
     * @throws IllegalArgumentException if blank
     */
    public static void requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException(fieldName + " must not be empty.");
    }

    /**
     * Validates email format.
     *
     * @param email email string to validate
     * @throws IllegalArgumentException if format is invalid
     */
    public static void validateEmail(String email) {
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            throw new IllegalArgumentException("Please enter a valid email address.");
    }

    /**
     * Validates password strength per SRS data dictionary.
     * Must be ≥8 chars, contain uppercase, digit, and special character.
     *
     * @param password plain-text password
     * @throws IllegalArgumentException if weak
     */
    public static void validatePassword(String password) {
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
     * Validates a monetary amount is positive and within max bounds.
     *
     * @param text raw text from input field
     * @return parsed double value
     * @throws IllegalArgumentException if invalid
     */
    public static double validateAmount(String text) {
        try {
            double val = Double.parseDouble(text.trim());
            if (val <= 0 || val > 9_999_999.99)
                throw new IllegalArgumentException(
                    "Amount must be a positive number (max 9,999,999.99).");
            return val;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid numeric amount.");
        }
    }

    /**
     * Checks passwords match.
     *
     * @param password        original password
     * @param confirmPassword confirmation password
     * @throws IllegalArgumentException if they don't match
     */
    public static void passwordsMatch(String password, String confirmPassword) {
        if (!password.equals(confirmPassword))
            throw new IllegalArgumentException("Passwords do not match.");
    }
}