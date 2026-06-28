package app.models;

/**
 * Represents a monthly spending budget for a specific category.
 *
 * <p>Traceability: US#4 (Create/Edit Budget), US#5 (Budget Alert) — R5.1–R5.4, R6.1–R6.3</p>
 *
 * <p>SOLID — SRP: Holds budget data and derived status only.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class Budget {

    /** Unique identifier. */
    private String id;

    /** Owner user ID. */
    private String userId;

    /** Spending category (unique per user per month). */
    private String category;

    /** Maximum allowed spending amount. Must be > 0. */
    private double limitAmount;

    /** Actual amount spent so far (calculated from transactions). */
    private double spentAmount;

    /** Budget period start date "dd/MM/yyyy". */
    private String startDate;

    /** Budget period end date "dd/MM/yyyy". */
    private String endDate;

    /**
     * Alert threshold percentage (e.g., 80 means alert at 80% usage).
     * Values: 80 or 100.
     */
    private int alertThreshold;

    /**
     * Default constructor for JSON deserialization.
     */
    public Budget() {}

    /**
     * Constructs a new budget.
     *
     * @param id             unique budget ID
     * @param userId         owning user ID
     * @param category       spending category name
     * @param limitAmount    spending limit (> 0)
     * @param startDate      start date string
     * @param endDate        end date string
     * @param alertThreshold percentage at which to alert (80 or 100)
     */
    public Budget(String id, String userId, String category, double limitAmount,
                  String startDate, String endDate, int alertThreshold) {
        this.id = id;
        this.userId = userId;
        this.category = category;
        this.limitAmount = limitAmount;
        this.spentAmount = 0.0;
        this.startDate = startDate;
        this.endDate = endDate;
        this.alertThreshold = alertThreshold;
    }

    // ── Derived methods ───────────────────────────────────────────────────────

    /**
     * Returns the remaining budget (limit - spent). Can be negative if exceeded.
     *
     * @return remaining budget amount
     */
    public double getRemainingAmount() {
        return limitAmount - spentAmount;
    }

    /**
     * Returns usage percentage (0–100+).
     *
     * @return percentage of budget used
     */
    public double getUsagePercentage() {
        if (limitAmount == 0) return 0;
        return (spentAmount / limitAmount) * 100.0;
    }

    /**
     * Returns the budget status string based on usage.
     * Values: "On Track", "Near Limit", "Exceeded"
     *
     * <p>Traceability: US#5 — R6.3 budget alert logic.</p>
     *
     * @return human-readable status
     */
    public String getStatus() {
        double pct = getUsagePercentage();
        if (pct >= 100) return "Exceeded";
        if (pct >= alertThreshold) return "Near Limit";
        return "On Track";
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    /** @return budget ID */
    public String getId() { return id; }

    /** @return owner user ID */
    public String getUserId() { return userId; }

    /** @return category name */
    public String getCategory() { return category; }

    /** @return spending limit */
    public double getLimitAmount() { return limitAmount; }

    /** @return amount spent so far */
    public double getSpentAmount() { return spentAmount; }

    /** @return start date string */
    public String getStartDate() { return startDate; }

    /** @return end date string */
    public String getEndDate() { return endDate; }

    /** @return alert threshold percentage */
    public int getAlertThreshold() { return alertThreshold; }

    // ── Setters ──────────────────────────────────────────────────────────────

    /** @param limitAmount new spending limit */
    public void setLimitAmount(double limitAmount) { this.limitAmount = limitAmount; }

    /** @param spentAmount updated amount spent */
    public void setSpentAmount(double spentAmount) { this.spentAmount = spentAmount; }

    /** @param alertThreshold new alert threshold */
    public void setAlertThreshold(int alertThreshold) { this.alertThreshold = alertThreshold; }
}