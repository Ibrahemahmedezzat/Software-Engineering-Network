package app.controllers;

import app.models.Transaction;
import app.services.TransactionService;
import app.services.UserService;

import java.util.List;
import java.util.Map;

/**
 * Controller connecting transaction UI screens to TransactionService.
 *
 * <p>Traceability: US#3 (Add Transaction), US#9 (Filter History), US#10 (Dashboard)</p>
 *
 * <p>SOLID — SRP: Handles only transaction UI-to-service coordination.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class TransactionController {

    private static TransactionController instance;

    /** @return shared TransactionController instance */
    public static TransactionController getInstance() {
        if (instance == null) instance = new TransactionController();
        return instance;
    }

    private final TransactionService service = TransactionService.getInstance();
    private final UserService userService    = UserService.getInstance();

    private TransactionController() {}

    /**
     * Adds a new transaction for the current user.
     *
     * <p>Traceability: US#3 Normal Scenario steps 7–10.</p>
     */
    public Transaction addTransaction(String type, double amount, String category,
                                      String description, String paymentMethod, String date) {
        String userId = userService.getCurrentUser().getId();
        return service.addTransaction(userId, type, amount, category,
                                      description, paymentMethod, date);
    }

    /**
     * Deletes a transaction.
     *
     * @param transactionId the transaction to delete
     */
    public void deleteTransaction(String transactionId) {
        String userId = userService.getCurrentUser().getId();
        service.deleteTransaction(transactionId, userId);
    }

    /**
     * Returns all transactions for current user (newest first).
     *
     * <p>Traceability: US#9 — R9.1.</p>
     */
    public List<Transaction> getAllTransactions() {
        return service.getTransactionsForUser(userService.getCurrentUser().getId());
    }

    /**
     * Returns transactions filtered by category.
     *
     * <p>Traceability: US#9 — R9.2.</p>
     */
    public List<Transaction> filterByCategory(String category) {
        return service.filterByCategory(userService.getCurrentUser().getId(), category);
    }

    /**
     * Returns transactions filtered by type.
     */
    public List<Transaction> filterByType(String type) {
        return service.filterByType(userService.getCurrentUser().getId(), type);
    }

    /**
     * Returns N most recent transactions.
     *
     * <p>Traceability: US#10 — R10.3.</p>
     */
    public List<Transaction> getRecentTransactions(int limit) {
        return service.getRecentTransactions(userService.getCurrentUser().getId(), limit);
    }

    /** @return total income for current user */
    public double getTotalIncome() {
        return service.getTotalIncome(userService.getCurrentUser().getId());
    }

    /** @return total expenses for current user */
    public double getTotalExpenses() {
        return service.getTotalExpenses(userService.getCurrentUser().getId());
    }

    /** @return current balance for current user */
    public double getBalance() {
        return service.getBalance(userService.getCurrentUser().getId());
    }

    /** @return expenses grouped by category */
    public Map<String, Double> getExpensesByCategory() {
        return service.getExpensesByCategory(userService.getCurrentUser().getId());
    }

    /** @return predefined expense categories */
    public List<String> getExpenseCategories() {
        return TransactionService.EXPENSE_CATEGORIES;
    }

    /** @return predefined income categories */
    public List<String> getIncomeCategories() {
        return TransactionService.INCOME_CATEGORIES;
    }
}