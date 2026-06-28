package app.models;

/**
 * Represents a system notification sent to the user.
 *
 * <p>Traceability: US#5 (Budget Alert), US#11 (Notifications Center) — R6.3</p>
 *
 * <p>SOLID — SRP: Pure notification data entity.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class Notification {

    /** Notification types as constants. */
    public static final String TYPE_BUDGET_ALERT    = "BUDGET_ALERT";
    public static final String TYPE_BUDGET_EXCEEDED = "BUDGET_EXCEEDED";
    public static final String TYPE_GOAL_COMPLETE   = "GOAL_COMPLETE";
    public static final String TYPE_GOAL_PROGRESS   = "GOAL_PROGRESS";

    /** Unique identifier. */
    private String id;

    /** Owner user ID. */
    private String userId;

    /** Notification type (see constants above). */
    private String type;

    /** Notification message text. Max 255 chars. */
    private String message;

    /** Whether the user has read this notification. */
    private boolean read;

    /** Generation timestamp (epoch millis). */
    private long timestamp;

    /**
     * Default constructor for JSON deserialization.
     */
    public Notification() {}

    /**
     * Constructs a new notification.
     *
     * @param id      unique notification ID
     * @param userId  owner user ID
     * @param type    notification type constant
     * @param message notification message text
     */
    public Notification(String id, String userId, String type, String message) {
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.message = message;
        this.read = false;
        this.timestamp = System.currentTimeMillis();
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    /** @return notification ID */
    public String getId() { return id; }

    /** @return owner user ID */
    public String getUserId() { return userId; }

    /** @return notification type */
    public String getType() { return type; }

    /** @return message text */
    public String getMessage() { return message; }

    /** @return true if already read */
    public boolean isRead() { return read; }

    /** @return generation timestamp */
    public long getTimestamp() { return timestamp; }

    // ── Setters ──────────────────────────────────────────────────────────────

    /** @param read mark as read or unread */
    public void setRead(boolean read) { this.read = read; }
}