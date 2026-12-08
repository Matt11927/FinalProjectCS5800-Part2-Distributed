package application;

import domain.Notification;
import Strategy.NotificationStrategy;

public class NotificationService {

    private final NotificationStrategy strategy;

    public NotificationService(
            NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    public Notification notifyMissionUpdate(
            String message) {

        return strategy.createNotification(message);
    }
}