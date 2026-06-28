package app.models;

/**
 * Represents a single financial transaction (income or expense).
 *
 * <p>Traceability: US#3 (Add Transaction), US#9 (Filter History) — R2.1, R3.1, R9.1</p>
 *
 * <p>SOLID — SRP: Pure data model, no UI or business logic.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class Transaction {

    /** Unique identifier for this transaction. */
    private String id;

    /** Owner user ID. */
    private String userId;

    /** Transaction type: "INCOME" or "EXPENSE". */
    private String type;

    /** Amount in user's currency. Must be > 0, max 9999999.99. */
    private double amount;

    /** Expense/income category (e.g., "Food & Dining", "Salary"). */
    private String category;

    /** Optional description or note. Max 200 characters. */
    private String description;

    /** Optional payment method (e.g., "Cash", "Credit Card"). */
    private String paymentMethod;

    /** Transaction date in format "dd/MM/yyyy". */
    private String date;

    /** Creation timestamp (epoch millis). */
    private long createdAt;

    /**
     * Default constructor for JSON deserialization.
     */
    public Transaction() {}

    /**
     * Constructs a new transaction.
     *
     * @param id            unique transaction ID
     * @param userId        owning user's ID
     * @param type          "INCOME" or "EXPENSE"
     * @param amount        positive monetary amount
     * @param category      expense/income category
     * @param description   optional note
     * @param paymentMethod optional payment method
     * @param date          date string "dd/MM/yyyy"
     */
    public Transaction(String id, String userId, String type, double amount,
                       String category, String description,
                       String paymentMethod, String date) {
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.paymentMethod = paymentMethod;
        this.date = date;
        this.createdAt = System.currentTimeMillis();
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    /** @return transaction ID */
    public String getId() { return id; }

    /** @return owner user ID */
    public String getUserId() { return userId; }

    /** @return "INCOME" or "EXPENSE" */
    public String getType() { return type; }

    /** @return monetary amount */
    public double getAmount() { return amount; }

    /** @return category name */
    public String getCategory() { return category; }

    /** @return optional description */
    public String getDescription() { return description; }

    /** @return optional payment method */
    public String getPaymentMethod() { return paymentMethod; }

    /** @return date string */
    public String getDate() { return date; }

    /** @return creation timestamp */
    public long getCreatedAt() { return createdAt; }

    /** @return true if this transaction is an expense */
    public boolean isExpense() { return "EXPENSE".equalsIgnoreCase(type); }

    /** @return true if this transaction is income */
    public boolean isIncome() { return "INCOME".equalsIgnoreCase(type); }

    // ── Setters ──────────────────────────────────────────────────────────────

    /** @param category updated category */
    public void setCategory(String category) { this.category = category; }

    /** @param description updated description */
    public void setDescription(String description) { this.description = description; }
}