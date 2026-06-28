package app.data;

import app.models.*;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.util.List;

/**
 * Singleton data access layer that persists all application data as JSON files.
 *
 * <p>Traceability: All User Stories — data persistence layer for all entities.</p>
 *
 * <p>SOLID — SRP: Single responsibility of managing file-based data storage.</p>
 * <p>SOLID — DIP: Services depend on this abstraction, not on specific file formats.</p>
 *
 * <p>Design Pattern — <b>Singleton</b>: Only one FileDatabase instance exists per JVM session,
 * ensuring consistent in-memory state and preventing concurrent file conflicts.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class FileDatabase {

    // ── Singleton ─────────────────────────────────────────────────────────────

    /** The single instance of this class. */
    private static FileDatabase instance;

    /**
     * Returns the singleton instance, creating it on first call.
     *
     * @return the FileDatabase singleton
     */
    public static FileDatabase getInstance() {
        if (instance == null) {
            instance = new FileDatabase();
        }
        return instance;
    }

    // ── File paths ────────────────────────────────────────────────────────────

    private static final String DATA_DIR       = "data" + File.separator;
    private static final String USERS_FILE          = DATA_DIR + "users.json";
    private static final String TRANSACTIONS_FILE   = DATA_DIR + "transactions.json";
    private static final String BUDGETS_FILE         = DATA_DIR + "budgets.json";
    private static final String GOALS_FILE           = DATA_DIR + "goals.json";
    private static final String NOTIFICATIONS_FILE   = DATA_DIR + "notifications.json";

    // ── In-memory caches ──────────────────────────────────────────────────────

    private List<User>         users;
    private List<Transaction>  transactions;
    private List<Budget>       budgets;
    private List<Goal>         goals;
    private List<Notification> notifications;

    /**
     * Private constructor — loads all data from JSON files into memory.
     */
    private FileDatabase() {
        loadAll();
    }

    /**
     * Loads all data collections from their respective JSON files.
     * Called once on startup to restore persisted state.
     */
    private void loadAll() {
        users         = JsonManager.readList(USERS_FILE,
                            new TypeToken<List<User>>(){}.getType());
        transactions  = JsonManager.readList(TRANSACTIONS_FILE,
                            new TypeToken<List<Transaction>>(){}.getType());
        budgets       = JsonManager.readList(BUDGETS_FILE,
                            new TypeToken<List<Budget>>(){}.getType());
        goals         = JsonManager.readList(GOALS_FILE,
                            new TypeToken<List<Goal>>(){}.getType());
        notifications = JsonManager.readList(NOTIFICATIONS_FILE,
                            new TypeToken<List<Notification>>(){}.getType());
    }

    // ── Users ─────────────────────────────────────────────────────────────────

    /**
     * Returns the in-memory list of all users.
     * @return mutable list of users
     */
    public List<User> getUsers() { return users; }

    /**
     * Persists the current users list to disk.
     */
    public void saveUsers() { JsonManager.writeList(USERS_FILE, users); }

    // ── Transactions ──────────────────────────────────────────────────────────

    /**
     * Returns the in-memory list of all transactions.
     * @return mutable list of transactions
     */
    public List<Transaction> getTransactions() { return transactions; }

    /**
     * Persists the current transactions list to disk.
     */
    public void saveTransactions() { JsonManager.writeList(TRANSACTIONS_FILE, transactions); }

    // ── Budgets ───────────────────────────────────────────────────────────────

    /**
     * Returns the in-memory list of all budgets.
     * @return mutable list of budgets
     */
    public List<Budget> getBudgets() { return budgets; }

    /**
     * Persists the current budgets list to disk.
     */
    public void saveBudgets() { JsonManager.writeList(BUDGETS_FILE, budgets); }

    // ── Goals ─────────────────────────────────────────────────────────────────

    /**
     * Returns the in-memory list of all goals.
     * @return mutable list of goals
     */
    public List<Goal> getGoals() { return goals; }

    /**
     * Persists the current goals list to disk.
     */
    public void saveGoals() { JsonManager.writeList(GOALS_FILE, goals); }

    // ── Notifications ─────────────────────────────────────────────────────────

    /**
     * Returns the in-memory list of all notifications.
     * @return mutable list of notifications
     */
    public List<Notification> getNotifications() { return notifications; }

    /**
     * Persists the current notifications list to disk.
     */
    public void saveNotifications() { JsonManager.writeList(NOTIFICATIONS_FILE, notifications); }
}