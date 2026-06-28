package app.services;

import app.data.FileDatabase;
import app.models.Goal;
import app.models.Notification;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service class managing financial savings goals.
 *
 * <p>Traceability: US#6 (Set and Track Financial Goals) — R8.1, R8.2</p>
 *
 * <p>SOLID — SRP: Only manages goal lifecycle and progress tracking.</p>
 * <p>Design Pattern — <b>Singleton</b>.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class GoalService {

    // ── Singleton ─────────────────────────────────────────────────────────────

    private static GoalService instance;

    /** @return shared GoalService instance */
    public static GoalService getInstance() {
        if (instance == null) instance = new GoalService();
        return instance;
    }

    private final FileDatabase db = FileDatabase.getInstance();

    private GoalService() {}

    // ── CRUD ──────────────────────────────────────────────────────────────────

    /**
     * Creates a new savings goal.
     *
     * <p>Traceability: US#6 Normal Scenario steps 5–8.</p>
     *
     * @param userId        owner user ID
     * @param name          goal name (max 100 chars)
     * @param targetAmount  target amount (> 0)
     * @param currentAmount initial saved amount
     * @param deadline      deadline "dd/MM/yyyy"
     * @return the created Goal
     */
    public Goal createGoal(String userId, String name, double targetAmount,
                            double currentAmount, String deadline) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Goal name must not be empty.");
        if (targetAmount <= 0)
            throw new IllegalArgumentException("Target amount must be greater than 0.");
        if (currentAmount < 0 || currentAmount > targetAmount)
            throw new IllegalArgumentException("Initial amount must be between 0 and target.");

        String id = UUID.randomUUID().toString();
        Goal goal = new Goal(id, userId, name.trim(), targetAmount, currentAmount, deadline);
        db.getGoals().add(goal);
        db.saveGoals();
        return goal;
    }

    /**
     * Adds a contribution to an existing goal and checks for completion.
     *
     * <p>Traceability: US#6 steps 9–10 — progress tracking.</p>
     *
     * @param goalId     goal ID
     * @param userId     owner ID
     * @param contribution amount to add
     */
    public void contributeToGoal(String goalId, String userId, double contribution) {
        Goal goal = findById(goalId)
                .orElseThrow(() -> new IllegalArgumentException("Goal not found."));

        if (!goal.getUserId().equals(userId))
            throw new IllegalArgumentException("Unauthorized access to goal.");

        double before = goal.getProgressPercentage();
        goal.setCurrentAmount(goal.getCurrentAmount() + contribution);
        db.saveGoals();

        // Fire notification if goal is now completed
        if (before < 100 && goal.getProgressPercentage() >= 100) {
            NotificationService.getInstance().createBudgetAlert(userId,
                Notification.TYPE_GOAL_COMPLETE,
                "Congratulations! You've completed your goal: " + goal.getName() + "! 🎉");
        }
    }

    /**
     * Deletes a goal.
     *
     * @param goalId goal to delete
     * @param userId owner ID
     */
    public void deleteGoal(String goalId, String userId) {
        db.getGoals().removeIf(
            g -> g.getId().equals(goalId) && g.getUserId().equals(userId));
        db.saveGoals();
    }

    /**
     * Updates goal details.
     *
     * @param goalId       ID of goal to update
     * @param name         new name
     * @param targetAmount new target
     * @param deadline     new deadline
     */
    public void updateGoal(String goalId, String name, double targetAmount, String deadline) {
        Goal g = findById(goalId)
                .orElseThrow(() -> new IllegalArgumentException("Goal not found."));
        g.setName(name);
        g.setTargetAmount(targetAmount);
        g.setDeadline(deadline);
        db.saveGoals();
    }

    // ── Queries ───────────────────────────────────────────────────────────────

    /**
     * Returns all goals for a user.
     *
     * @param userId the user ID
     * @return list of goals
     */
    public List<Goal> getGoalsForUser(String userId) {
        return db.getGoals().stream()
                .filter(g -> g.getUserId().equals(userId))
                .sorted(Comparator.comparingLong(Goal::getCreatedAt).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Returns count of active (in-progress) goals.
     *
     * @param userId user ID
     * @return count of in-progress goals
     */
    public long getActiveGoalCount(String userId) {
        return getGoalsForUser(userId).stream()
                .filter(g -> g.getStatus().equals("In Progress"))
                .count();
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private Optional<Goal> findById(String id) {
        return db.getGoals().stream().filter(g -> g.getId().equals(id)).findFirst();
    }
}