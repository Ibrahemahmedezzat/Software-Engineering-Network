package app.controllers;

import app.services.ReportService;
import app.services.UserService;

import java.util.Map;

/**
 * Controller connecting report UI to ReportService.
 *
 * <p>Traceability: US#7 (View Reports and Analytics)</p>
 *
 * <p>SOLID — SRP: Handles only report data retrieval for the UI.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class ReportController {

    private static ReportController instance;

    /** @return shared ReportController instance */
    public static ReportController getInstance() {
        if (instance == null) instance = new ReportController();
        return instance;
    }

    private final ReportService service   = ReportService.getInstance();
    private final UserService userService = UserService.getInstance();

    private ReportController() {}

    /** @return expense data for PieChart */
    public Map<String, Double> getPieData() {
        return service.getExpensePieData(userService.getCurrentUser().getId());
    }

    /** @return monthly data for BarChart */
    public Map<String, double[]> getBarData() {
        return service.getMonthlyBarData(userService.getCurrentUser().getId());
    }

    /** @return insight message string */
    public String getInsight() {
        return service.generateInsight(userService.getCurrentUser().getId());
    }

    /** @return total income */
    public double getTotalIncome() {
        return service.getTotalIncome(userService.getCurrentUser().getId());
    }

    /** @return total expenses */
    public double getTotalExpenses() {
        return service.getTotalExpenses(userService.getCurrentUser().getId());
    }
}