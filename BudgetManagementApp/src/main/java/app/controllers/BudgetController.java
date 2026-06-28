package app.controllers;

import app.models.Budget;
import app.services.BudgetService;
import app.services.UserService;

import java.util.List;

/**
 * Controller connecting budget UI screens to BudgetService.
 *
 * <p>Traceability: US#4 (Create/Edit Budget), US#5 (Budget Alert)</p>
 *
 * <p>SOLID — SRP: Handles only budget UI-to-service coordination.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class BudgetController {

    private static BudgetController instance;

    /** @return shared BudgetController instance */
    public static BudgetController getInstance() {
        if (instance == null) instance = new BudgetController();
        return instance;
    }

    private final BudgetService service   = BudgetService.getInstance();
    private final UserService userService = UserService.getInstance();

    private BudgetController() {}

    /**
     * Creates a new budget for the current user.
     *
     * <p>Traceability: US#4 Normal Scenario steps 6–9.</p>
     */
    public Budget createBudget(String category, double limit,
                                String start, String end, int threshold) {
        return service.createBudget(
            userService.getCurrentUser().getId(),
            category, limit, start, end, threshold);
    }

    /**
     * Updates an existing budget.
     */
    public void updateBudget(String budgetId, double newLimit, int threshold) {
        service.updateBudget(budgetId, newLimit, threshold);
    }

    /**
     * Deletes a budget.
     */
    public void deleteBudget(String budgetId) {
        service.deleteBudget(budgetId, userService.getCurrentUser().getId());
    }

    /**
     * Returns all budgets for current user.
     */
    public List<Budget> getAllBudgets() {
        return service.getBudgetsForUser(userService.getCurrentUser().getId());
    }

    /**
     * Returns budgets that are near or over their limit.
     *
     * <p>Traceability: US#5 — R6.3.</p>
     */
    public List<Budget> getAlertBudgets() {
        return service.getAlertBudgets(userService.getCurrentUser().getId());
    }
}