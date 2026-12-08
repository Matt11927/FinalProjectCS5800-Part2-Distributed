package application;

import factory.ServiceFactory;
import Strategy.NotificationStrategy;
import domain.Notification;

public class NotificationService {

    private final NotificationStrategy strategy;

    public NotificationService() {
        this.strategy =
                ServiceFactory.createNotificationStrategy();
    }

    public Notification notifyMissionUpdate(
            String message) {

        return strategy.createNotification(message);
    }
}