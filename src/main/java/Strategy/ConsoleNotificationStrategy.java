package Strategy;

import Strategy.NotificationStrategy;
import domain.Notification;

public class ConsoleNotificationStrategy implements NotificationStrategy {

    @Override
    public Notification createNotification(String message) {
        return new Notification(message);
    }
}