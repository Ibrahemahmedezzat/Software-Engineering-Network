package app.controllers;

import app.models.Notification;
import app.services.NotificationService;
import app.services.UserService;

import java.util.List;

/**
 * Controller connecting notification UI to NotificationService.
 *
 * <p>Traceability: US#11 (Notifications Center)</p>
 *
 * <p>SOLID — SRP: Handles only notification UI coordination.</p>
 *
 * @author BudgetApp Team
 * @version 1.0
 */
public class NotificationController {

    private static NotificationController instance;

    /** @return shared NotificationController instance */
    public static NotificationController getInstance() {
        if (instance == null) instance = new NotificationController();
        return instance;
    }

    private final NotificationService service = NotificationService.getInstance();
    private final UserService userService      = UserService.getInstance();

    private NotificationController() {}

    /** @return all notifications for current user */
    public List<Notification> getAll() {
        return service.getNotificationsForUser(userService.getCurrentUser().getId());
    }

    /** @return count of unread notifications */
    public long getUnreadCount() {
        return service.getUnreadCount(userService.getCurrentUser().getId());
    }

    /** Marks a notification as read. */
    public void markAsRead(String id) { service.markAsRead(id); }

    /** Marks all as read. */
    public void markAllAsRead() {
        service.markAllAsRead(userService.getCurrentUser().getId());
    }

    /** Clears all notifications. */
    public void clearAll() {
        service.clearAll(userService.getCurrentUser().getId());
    }
}