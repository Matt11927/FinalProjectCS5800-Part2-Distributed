package Strategy;

import domain.Notification;

public interface NotificationStrategy {

    Notification createNotification(String message);

}