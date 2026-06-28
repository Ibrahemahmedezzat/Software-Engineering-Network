package app.services;

import app.data.FileDatabase;
import app.models.Budget;
import app.models.Notification;
import app.models.Transaction;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Service class handling all transaction business logic.
 *
 * <p>Traceability:
 * US#3 (Add Transaction) — R2.1–R2.3, R3.1–R3.3 |
 * US#9 (Filter History) — R9.1–R9.2 |
 * US#10 (Dashboard) — R10.2–R10.3</p>
 *
 * <p>SOLID — SRP: Only manages transaction CRUD and filtering.</p>
 * <p>SOLID — OCP: New filter types can be added without modifying existing methods.</p>
 *
 * <p>Design Pattern — <b>Singleton</b>: Shared service instance across the app.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class TransactionService {

    // ── Singleton ─────────────────────────────────────────────────────────────

    private static TransactionService instance;

    /** @return shared TransactionService instance */
    public static TransactionService getInstance() {
        if (instance == null) instance = new TransactionService();
        return instance;
    }

    private final FileDatabase db = FileDatabase.getInstance();
    private static final DateTimeFormatter DATE_FMT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private TransactionService() {}

    // ── Predefined Categories ─────────────────────────────────────────────────

    /** Predefined expense categories from SRS R4.1. */
    public static final List<String> EXPENSE_CATEGORIES = List.of(
            "Food & Dining", "Transportation", "Bills & Utilities",
            "Entertainment", "Groceries", "Healthcare", "Shopping",
            "Education", "Travel", "Other"
    );

    /** Predefined income categories. */
    public static final List<String> INCOME_CATEGORIES = List.of(
            "Salary", "Freelance", "Business", "Investment",
            "Gift", "Other"
    );

    // ── CRUD ──────────────────────────────────────────────────────────────────

    /**
     * Adds a new transaction for the current user.
     * After saving, automatically checks budget thresholds and generates alerts.
     *
     * <p>Traceability: US#3 Normal Scenario steps 7–10, US#5 (budget alerts).</p>
     *
     * @param userId        owning user ID
     * @param type          "INCOME" or "EXPENSE"
     * @param amount        positive amount
     * @param category      transaction category
     * @param description   optional description
     * @param paymentMethod optional payment method
     * @param date          date string "dd/MM/yyyy"
     * @return the created Transaction
     * @throws IllegalArgumentException if amount is invalid
     */
    public Transaction addTransaction(String userId, String type, double amount,
                                      String category, String description,
                                      String paymentMethod, String date) {
        if (amount <= 0 || amount > 9_999_999.99)
            throw new IllegalArgumentException("Amount must be a positive number (max 9,999,999.99).");
        if (category == null || category.isBlank())
            throw new IllegalArgumentException("Category must be selected.");

        String id = UUID.randomUUID().toString();
        Transaction t = new Transaction(id, userId, type, amount,
                category, description, paymentMethod, date);

        db.getTransactions().add(t);
        db.saveTransactions();

        // After adding an expense, update related budgets and check alerts — US#5
        if ("EXPENSE".equalsIgnoreCase(type)) {
            updateBudgetSpending(userId, category, amount);
        }

        return t;
    }

    /**
     * Deletes a transaction by ID and adjusts the related budget if applicable.
     *
     * @param transactionId the ID of the transaction to delete
     * @param userId        owner's user ID (security check)
     */
    public void deleteTransaction(String transactionId, String userId) {
        Optional<Transaction> opt = db.getTransactions().stream()
                .filter(t -> t.getId().equals(transactionId) && t.getUserId().equals(userId))
                .findFirst();

        opt.ifPresent(t -> {
            db.getTransactions().remove(t);
            db.saveTransactions();
            if (t.isExpense()) {
                adjustBudgetSpending(userId, t.getCategory(), -t.getAmount());
            }
        });
    }

    // ── Queries ───────────────────────────────────────────────────────────────

    /**
     * Returns all transactions for a given user, sorted newest first.
     *
     * <p>Traceability: US#9 — R9.1.</p>
     *
     * @param userId the user ID
     * @return sorted list of transactions
     */
    public List<Transaction> getTransactionsForUser(String userId) {
        return db.getTransactions().stream()
                .filter(t -> t.getUserId().equals(userId))
                .sorted(Comparator.comparingLong(Transaction::getCreatedAt).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Filters transactions by category for a user.
     *
     * <p>Traceability: US#9 — R9.2 filter by category.</p>
     *
     * @param userId   the user ID
     * @param category category to filter by
     * @return filtered transaction list
     */
    public List<Transaction> filterByCategory(String userId, String category) {
        return getTransactionsForUser(userId).stream()
                .filter(t -> t.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    /**
     * Filters transactions by type ("INCOME" or "EXPENSE").
     *
     * @param userId the user ID
     * @param type   "INCOME" or "EXPENSE"
     * @return filtered list
     */
    public List<Transaction> filterByType(String userId, String type) {
        return getTransactionsForUser(userId).stream()
                .filter(t -> t.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }

    /**
     * Returns the N most recent transactions for dashboard display.
     *
     * <p>Traceability: US#10 — R10.3 recent transactions.</p>
     *
     * @param userId the user ID
     * @param limit  maximum number of transactions to return
     * @return recent transactions (up to limit)
     */
    public List<Transaction> getRecentTransactions(String userId, int limit) {
        return getTransactionsForUser(userId).stream()
                .limit(limit)
                .collect(Collectors.toList());
    }

    /**
     * Calculates total income for a user.
     *
     * <p>Traceability: US#10 — R10.2 total income.</p>
     *
     * @param userId the user ID
     * @return sum of all income amounts
     */
    public double getTotalIncome(String userId) {
        return db.getTransactions().stream()
                .filter(t -> t.getUserId().equals(userId) && t.isIncome())
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    /**
     * Calculates total expenses for a user.
     *
     * <p>Traceability: US#10 — R10.2 total expense.</p>
     *
     * @param userId the user ID
     * @return sum of all expense amounts
     */
    public double getTotalExpenses(String userId) {
        return db.getTransactions().stream()
                .filter(t -> t.getUserId().equals(userId) && t.isExpense())
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    /**
     * Calculates current balance (income - expenses).
     *
     * <p>Traceability: US#10 — R10.2 remaining balance.</p>
     *
     * @param userId the user ID
     * @return current balance
     */
    public double getBalance(String userId) {
        return getTotalIncome(userId) - getTotalExpenses(userId);
    }

    /**
     * Returns total expenses grouped by category for a user.
     * Used by ReportScreen PieChart.
     *
     * <p>Traceability: US#7 — R7.3 charts and graphs.</p>
     *
     * @param userId the user ID
     * @return map of category name to total amount
     */
    public Map<String, Double> getExpensesByCategory(String userId) {
        Map<String, Double> result = new LinkedHashMap<>();
        db.getTransactions().stream()
                .filter(t -> t.getUserId().equals(userId) && t.isExpense())
                .forEach(t -> result.merge(t.getCategory(), t.getAmount(), Double::sum));
        return result;
    }

    /**
     * Returns monthly totals for income and expenses (last 6 months).
     * Used by ReportScreen BarChart.
     *
     * <p>Traceability: US#7 — R7.2, R7.3.</p>
     *
     * @param userId the user ID
     * @return map of "MMM yyyy" label to double[]{income, expense}
     */
    public Map<String, double[]> getMonthlyTotals(String userId) {
        Map<String, double[]> monthly = new LinkedHashMap<>();
        LocalDate now = LocalDate.now();

        for (int i = 5; i >= 0; i--) {
            LocalDate month = now.minusMonths(i);
            String key = month.format(DateTimeFormatter.ofPattern("MMM yyyy"));
            monthly.put(key, new double[]{0.0, 0.0});
        }

        db.getTransactions().stream()
                .filter(t -> t.getUserId().equals(userId))
                .forEach(t -> {
                    try {
                        LocalDate date = LocalDate.parse(t.getDate(), DATE_FMT);
                        String key = date.format(DateTimeFormatter.ofPattern("MMM yyyy"));
                        if (monthly.containsKey(key)) {
                            double[] arr = monthly.get(key);
                            if (t.isIncome()) arr[0] += t.getAmount();
                            else arr[1] += t.getAmount();
                        }
                    } catch (Exception ignored) {}
                });

        return monthly;
    }

    // ── Budget Integration ────────────────────────────────────────────────────

    /**
     * Updates the spent amount on all matching budgets when a new expense is added.
     * Triggers notification if threshold is reached.
     *
     * <p>Traceability: US#5 — R5.3, R5.4, R6.1, R6.2, R6.3.</p>
     *
     * @param userId   user ID
     * @param category expense category
     * @param amount   expense amount
     */
    private void updateBudgetSpending(String userId, String category, double amount) {
        BudgetService.getInstance().updateSpentForCategory(userId, category, amount);
    }

    /**
     * Adjusts budget spending (used when deleting a transaction).
     *
     * @param userId   user ID
     * @param category expense category
     * @param delta    amount to add (negative to subtract)
     */
    private void adjustBudgetSpending(String userId, String category, double delta) {
        BudgetService.getInstance().updateSpentForCategory(userId, category, delta);
    }
}