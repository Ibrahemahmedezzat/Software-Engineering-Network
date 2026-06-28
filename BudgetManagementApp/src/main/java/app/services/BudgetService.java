package app.services;

import app.data.FileDatabase;
import app.models.Budget;
import app.models.Notification;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service handling all budget creation, tracking, and alert logic.
 *
 * <p>Traceability:
 * US#4 (Create/Edit Budget) — R5.1–R5.4 |
 * US#5 (Budget Over-Limit Alert) — R6.1–R6.3</p>
 *
 * <p>SOLID — SRP: Handles only budget business logic.</p>
 * <p>Design Pattern — <b>Singleton</b>.</p>
 * <p>Design Pattern — <b>Observer</b>: Notifies NotificationService when budget thresholds
 * are crossed, decoupling alert generation from budget state changes.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class BudgetService {

    // ── Singleton ─────────────────────────────────────────────────────────────

    private static BudgetService instance;

    /** @return shared BudgetService instance */
    public static BudgetService getInstance() {
        if (instance == null) instance = new BudgetService();
        return instance;
    }

    private final FileDatabase db = FileDatabase.getInstance();

    private BudgetService() {}

    // ── CRUD ──────────────────────────────────────────────────────────────────

    /**
     * Creates a new monthly budget for a category.
     * Throws if a budget already exists for that category and month.
     *
     * <p>Traceability: US#4 Normal Scenario steps 6–9 | Exceptional Scenario steps 4–5.</p>
     *
     * @param userId         owner user ID
     * @param category       spending category (unique per user per month)
     * @param limitAmount    spending limit (> 0)
     * @param startDate      period start "dd/MM/yyyy"
     * @param endDate        period end "dd/MM/yyyy"
     * @param alertThreshold percentage threshold for alerts (80 or 100)
     * @return the created Budget
     * @throws IllegalArgumentException if budget already exists or amount invalid
     */
    public Budget createBudget(String userId, String category, double limitAmount,
                                String startDate, String endDate, int alertThreshold) {
        if (limitAmount <= 0)
            throw new IllegalArgumentException("Budget amount must be greater than 0.");

        // Check for duplicate — US#4 Exceptional Scenario
        boolean exists = db.getBudgets().stream()
                .anyMatch(b -> b.getUserId().equals(userId)
                        && b.getCategory().equalsIgnoreCase(category)
                        && b.getStartDate().equals(startDate));
        if (exists) {
            throw new IllegalArgumentException(
                "A budget for this category already exists for this month. " +
                "Please edit the existing budget instead.");
        }

        String id = UUID.randomUUID().toString();
        Budget budget = new Budget(id, userId, category, limitAmount,
                startDate, endDate, alertThreshold);

        // Recalculate spent from existing transactions
        double spent = TransactionService.getInstance()
                .getTransactionsForUser(userId).stream()
                .filter(t -> t.isExpense() && t.getCategory().equalsIgnoreCase(category))
                .mapToDouble(t -> t.getAmount())
                .sum();
        budget.setSpentAmount(spent);

        db.getBudgets().add(budget);
        db.saveBudgets();
        return budget;
    }

    /**
     * Updates an existing budget's limit and threshold.
     *
     * <p>Traceability: US#4 — editing an existing budget.</p>
     *
     * @param budgetId       ID of the budget to update
     * @param newLimit       new spending limit
     * @param alertThreshold new alert threshold
     * @throws IllegalArgumentException if budget not found
     */
    public void updateBudget(String budgetId, double newLimit, int alertThreshold) {
        Budget b = findById(budgetId)
                .orElseThrow(() -> new IllegalArgumentException("Budget not found."));
        b.setLimitAmount(newLimit);
        b.setAlertThreshold(alertThreshold);
        db.saveBudgets();
    }

    /**
     * Deletes a budget by ID.
     *
     * @param budgetId budget to delete
     * @param userId   owner ID (security check)
     */
    public void deleteBudget(String budgetId, String userId) {
        db.getBudgets().removeIf(
            b -> b.getId().equals(budgetId) && b.getUserId().equals(userId));
        db.saveBudgets();
    }

    // ── Queries ───────────────────────────────────────────────────────────────

    /**
     * Returns all budgets for a user.
     *
     * @param userId the user ID
     * @return list of budgets
     */
    public List<Budget> getBudgetsForUser(String userId) {
        return db.getBudgets().stream()
                .filter(b -> b.getUserId().equals(userId))
                .collect(Collectors.toList());
    }

    /**
     * Returns budgets that are near or over their limit.
     * Used for dashboard warnings — US#10.
     *
     * @param userId the user ID
     * @return list of budgets with status "Near Limit" or "Exceeded"
     */
    public List<Budget> getAlertBudgets(String userId) {
        return getBudgetsForUser(userId).stream()
                .filter(b -> !b.getStatus().equals("On Track"))
                .collect(Collectors.toList());
    }

    // ── Budget Spending Update ─────────────────────────────────────────────────

    /**
     * Adds the given expense amount to all matching budgets for the user+category.
     * After updating, checks alert thresholds and fires notifications.
     *
     * <p>Traceability: US#5 — R5.3, R5.4, R6.1–R6.3.</p>
     *
     * <p>Design Pattern — <b>Observer</b>: calls NotificationService.createBudgetAlert()
     * when threshold is crossed, keeping budget logic decoupled from notification logic.</p>
     *
     * @param userId   user ID
     * @param category expense category name
     * @param amount   amount to add (may be negative for deletions)
     */
    public void updateSpentForCategory(String userId, String category, double amount) {
        db.getBudgets().stream()
                .filter(b -> b.getUserId().equals(userId)
                          && b.getCategory().equalsIgnoreCase(category))
                .forEach(b -> {
                    double before = b.getUsagePercentage();
                    b.setSpentAmount(Math.max(0, b.getSpentAmount() + amount));
                    double after = b.getUsagePercentage();
                    checkAndFireAlert(userId, b, before, after);
                });
        db.saveBudgets();
    }

    /**
     * Fires a notification if the budget crossed an alert threshold.
     *
     * <p>Traceability: US#5 Normal and Exceptional Scenarios.</p>
     *
     * @param userId user ID
     * @param b      the budget being checked
     * @param before usage percentage before update
     * @param after  usage percentage after update
     */
    private void checkAndFireAlert(String userId, Budget b, double before, double after) {
        NotificationService ns = NotificationService.getInstance();

        // Exceeded threshold (100%)
        if (before < 100 && after >= 100) {
            double excess = b.getSpentAmount() - b.getLimitAmount();
            ns.createBudgetAlert(userId, Notification.TYPE_BUDGET_EXCEEDED,
                String.format("Budget Exceeded — %s! You've exceeded your $%.2f budget by $%.2f.",
                        b.getCategory(), b.getLimitAmount(), excess));
        }
        // Near limit threshold
        else if (before < b.getAlertThreshold() && after >= b.getAlertThreshold() && after < 100) {
            ns.createBudgetAlert(userId, Notification.TYPE_BUDGET_ALERT,
                String.format("Budget Alert — %s: You've used %.1f%% of your %s budget.",
                        b.getCategory(), after, b.getCategory()));
        }
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private Optional<Budget> findById(String id) {
        return db.getBudgets().stream().filter(b -> b.getId().equals(id)).findFirst();
    }
}