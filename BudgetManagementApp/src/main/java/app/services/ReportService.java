package app.services;

import app.models.Transaction;

import java.util.*;

/**
 * Service generating financial reports and analytics data.
 *
 * <p>Traceability: US#7 (View Reports and Analytics) — R7.1–R7.3</p>
 *
 * <p>SOLID — SRP: Only responsible for report data aggregation.</p>
 * <p>SOLID — DIP: Depends on TransactionService abstraction for raw data.</p>
 * <p>Design Pattern — <b>Singleton</b>.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class ReportService {

    // ── Singleton ─────────────────────────────────────────────────────────────

    private static ReportService instance;

    /** @return shared ReportService instance */
    public static ReportService getInstance() {
        if (instance == null) instance = new ReportService();
        return instance;
    }

    private final TransactionService txService = TransactionService.getInstance();

    private ReportService() {}

    // ── Report Data ───────────────────────────────────────────────────────────

    /**
     * Returns expense breakdown by category for PieChart.
     *
     * <p>Traceability: US#7 — R7.3 pie chart of expenses by category.</p>
     *
     * @param userId user ID
     * @return map of category → total expense amount
     */
    public Map<String, Double> getExpensePieData(String userId) {
        return txService.getExpensesByCategory(userId);
    }

    /**
     * Returns monthly income vs expense data for BarChart.
     *
     * <p>Traceability: US#7 — R7.2, R7.3 bar chart income vs expenses.</p>
     *
     * @param userId user ID
     * @return map of month label → double[]{income, expense}
     */
    public Map<String, double[]> getMonthlyBarData(String userId) {
        return txService.getMonthlyTotals(userId);
    }

    /**
     * Generates a key insight message based on the user's spending data.
     *
     * <p>Traceability: US#7 Normal Scenario step 6.</p>
     *
     * @param userId user ID
     * @return insight message string
     */
    public String generateInsight(String userId) {
        Map<String, Double> byCategory = txService.getExpensesByCategory(userId);
        if (byCategory.isEmpty()) return "No spending data available yet.";

        String topCategory = byCategory.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("N/A");

        double totalExpenses = txService.getTotalExpenses(userId);
        double topAmount = byCategory.getOrDefault(topCategory, 0.0);
        double pct = totalExpenses > 0 ? (topAmount / totalExpenses) * 100 : 0;

        return String.format("Your highest spending category is %s (%.1f%% of total expenses). " +
                "Consider reviewing your %s budget.", topCategory, pct, topCategory);
    }

    /**
     * Returns total income for a user.
     *
     * <p>Traceability: US#7 — R7.1 income/expense summary.</p>
     *
     * @param userId user ID
     * @return total income
     */
    public double getTotalIncome(String userId) {
        return txService.getTotalIncome(userId);
    }

    /**
     * Returns total expenses for a user.
     *
     * @param userId user ID
     * @return total expenses
     */
    public double getTotalExpenses(String userId) {
        return txService.getTotalExpenses(userId);
    }
}