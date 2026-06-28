package app.models;

/**
 * Represents a financial savings goal set by the user.
 *
 * <p>Traceability: US#6 (Set and Track Financial Goals) — R8.1, R8.2</p>
 *
 * <p>SOLID — SRP: Data-only class for goal entity.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class Goal {

    /** Unique identifier. */
    private String id;

    /** Owner user ID. */
    private String userId;

    /** Goal name (e.g., "Summer Vacation"). Max 100 chars. */
    private String name;

    /** Target amount to save. Must be > 0. */
    private double targetAmount;

    /** Amount saved so far. 0 ≤ currentAmount ≤ targetAmount. */
    private double currentAmount;

    /** Deadline date string "dd/MM/yyyy". Must be a future date. */
    private String deadline;

    /** Creation timestamp. */
    private long createdAt;

    /**
     * Default constructor for JSON deserialization.
     */
    public Goal() {}

    /**
     * Constructs a new savings goal.
     *
     * @param id            unique goal ID
     * @param userId        owning user ID
     * @param name          goal name
     * @param targetAmount  target amount (> 0)
     * @param currentAmount initial saved amount
     * @param deadline      deadline date string
     */
    public Goal(String id, String userId, String name,
                double targetAmount, double currentAmount, String deadline) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.targetAmount = targetAmount;
        this.currentAmount = currentAmount;
        this.deadline = deadline;
        this.createdAt = System.currentTimeMillis();
    }

    // ── Derived methods ───────────────────────────────────────────────────────

    /**
     * Returns completion percentage (0–100).
     *
     * @return percentage of goal completed
     */
    public double getProgressPercentage() {
        if (targetAmount == 0) return 0;
        return Math.min((currentAmount / targetAmount) * 100.0, 100.0);
    }

    /**
     * Returns goal status.
     * Values: "Completed", "In Progress"
     *
     * @return status string
     */
    public String getStatus() {
        return currentAmount >= targetAmount ? "Completed" : "In Progress";
    }

    /**
     * Returns remaining amount needed.
     *
     * @return targetAmount - currentAmount
     */
    public double getRemainingAmount() {
        return Math.max(targetAmount - currentAmount, 0);
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    /** @return goal ID */
    public String getId() { return id; }

    /** @return owner user ID */
    public String getUserId() { return userId; }

    /** @return goal name */
    public String getName() { return name; }

    /** @return target savings amount */
    public double getTargetAmount() { return targetAmount; }

    /** @return amount saved so far */
    public double getCurrentAmount() { return currentAmount; }

    /** @return deadline date string */
    public String getDeadline() { return deadline; }

    /** @return creation timestamp */
    public long getCreatedAt() { return createdAt; }

    // ── Setters ──────────────────────────────────────────────────────────────

    /** @param currentAmount updated saved amount */
    public void setCurrentAmount(double currentAmount) {
        this.currentAmount = Math.min(currentAmount, targetAmount);
    }

    /** @param targetAmount updated target */
    public void setTargetAmount(double targetAmount) { this.targetAmount = targetAmount; }

    /** @param deadline updated deadline */
    public void setDeadline(String deadline) { this.deadline = deadline; }

    /** @param name updated goal name */
    public void setName(String name) { this.name = name; }
}