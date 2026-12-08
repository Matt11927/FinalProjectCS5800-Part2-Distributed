package LaunchService;

import Strategy.*;
import domain.Notification;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NotificationStrategyTest {

    @Test
    void shouldCreateNotification() {

        NotificationStrategy strategy = new Strategy.ConsoleNotificationStrategy();

        Notification notification =
                strategy.createNotification(
                        "Launch Delayed"
                );

        assertEquals(
                "Launch Delayed",
                notification.getMessage()
        );
    }
}