package app.services;

import app.data.FileDatabase;
import app.models.Notification;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service managing all user notifications.
 *
 * <p>Traceability: US#5 (Budget Alert), US#11 (Notifications Center) — R6.3</p>
 *
 * <p>SOLID — SRP: Only handles notification creation and retrieval.</p>
 * <p>Design Pattern — <b>Singleton</b>.</p>
 * <p>Design Pattern — <b>Observer</b>: Acts as the notification receiver in the
 * Budget/Goal → Notification observer chain.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class NotificationService {

    // ── Singleton ─────────────────────────────────────────────────────────────

    private static NotificationService instance;

    /** @return shared NotificationService instance */
    public static NotificationService getInstance() {
        if (instance == null) instance = new NotificationService();
        return instance;
    }

    private final FileDatabase db = FileDatabase.getInstance();

    private NotificationService() {}

    // ── Creation ──────────────────────────────────────────────────────────────

    /**
     * Creates and persists a new budget or goal notification.
     *
     * <p>Traceability: US#5 — notification creation after threshold crossed.</p>
     *
     * @param userId  recipient user ID
     * @param type    notification type constant from Notification class
     * @param message notification message text
     * @return created notification
     */
    public Notification createBudgetAlert(String userId, String type, String message) {
        String id = UUID.randomUUID().toString();
        Notification n = new Notification(id, userId, type, message);
        db.getNotifications().add(n);
        db.saveNotifications();
        return n;
    }

    // ── Queries ───────────────────────────────────────────────────────────────

    /**
     * Returns all notifications for a user, newest first.
     *
     * <p>Traceability: US#11 — R notification list display.</p>
     *
     * @param userId the user ID
     * @return list of notifications
     */
    public List<Notification> getNotificationsForUser(String userId) {
        return db.getNotifications().stream()
                .filter(n -> n.getUserId().equals(userId))
                .sorted(Comparator.comparingLong(Notification::getTimestamp).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Returns count of unread notifications.
     *
     * @param userId the user ID
     * @return count of unread notifications
     */
    public long getUnreadCount(String userId) {
        return db.getNotifications().stream()
                .filter(n -> n.getUserId().equals(userId) && !n.isRead())
                .count();
    }

    /**
     * Marks a specific notification as read.
     *
     * <p>Traceability: US#11 Normal Scenario step 6.</p>
     *
     * @param notificationId the notification ID
     */
    public void markAsRead(String notificationId) {
        db.getNotifications().stream()
                .filter(n -> n.getId().equals(notificationId))
                .findFirst()
                .ifPresent(n -> {
                    n.setRead(true);
                    db.saveNotifications();
                });
    }

    /**
     * Marks all notifications for a user as read.
     *
     * @param userId the user ID
     */
    public void markAllAsRead(String userId) {
        db.getNotifications().stream()
                .filter(n -> n.getUserId().equals(userId) && !n.isRead())
                .forEach(n -> n.setRead(true));
        db.saveNotifications();
    }

    /**
     * Clears all notifications for a user.
     *
     * @param userId the user ID
     */
    public void clearAll(String userId) {
        db.getNotifications().removeIf(n -> n.getUserId().equals(userId));
        db.saveNotifications();
    }
}