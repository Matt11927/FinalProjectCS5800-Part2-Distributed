package factory;

import Strategy.ConsoleNotificationStrategy;
import Strategy.NotificationStrategy;

public class ServiceFactory {

    private ServiceFactory() {
    }

    public static NotificationStrategy createNotificationStrategy() {
        return new ConsoleNotificationStrategy();
    }
}