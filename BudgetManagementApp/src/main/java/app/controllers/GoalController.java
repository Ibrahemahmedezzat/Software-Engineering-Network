package app.controllers;

import app.models.Goal;
import app.services.GoalService;
import app.services.UserService;

import java.util.List;

/**
 * Controller connecting goal UI screens to GoalService.
 *
 * <p>Traceability: US#6 (Set and Track Financial Goals)</p>
 *
 * <p>SOLID — SRP: Handles only goal UI-to-service coordination.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class GoalController {

    private static GoalController instance;

    /** @return shared GoalController instance */
    public static GoalController getInstance() {
        if (instance == null) instance = new GoalController();
        return instance;
    }

    private final GoalService service     = GoalService.getInstance();
    private final UserService userService = UserService.getInstance();

    private GoalController() {}

    /**
     * Creates a new goal.
     *
     * <p>Traceability: US#6 Normal Scenario steps 5–8.</p>
     */
    public Goal createGoal(String name, double target, double initial, String deadline) {
        return service.createGoal(
            userService.getCurrentUser().getId(),
            name, target, initial, deadline);
    }

    /**
     * Adds a contribution to a goal.
     *
     * <p>Traceability: US#6 steps 9–10.</p>
     */
    public void contribute(String goalId, double amount) {
        service.contributeToGoal(goalId, userService.getCurrentUser().getId(), amount);
    }

    /**
     * Deletes a goal.
     */
    public void deleteGoal(String goalId) {
        service.deleteGoal(goalId, userService.getCurrentUser().getId());
    }

    /**
     * Updates goal details.
     */
    public void updateGoal(String goalId, String name, double target, String deadline) {
        service.updateGoal(goalId, name, target, deadline);
    }

    /**
     * Returns all goals for current user.
     */
    public List<Goal> getAllGoals() {
        return service.getGoalsForUser(userService.getCurrentUser().getId());
    }

    /** @return count of active goals */
    public long getActiveGoalCount() {
        return service.getActiveGoalCount(userService.getCurrentUser().getId());
    }
}