package LaunchService;

import application.NotificationService;
import domain.Notification;
import org.junit.jupiter.api.Test;
import Strategy.ConsoleNotificationStrategy;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NotificationServiceTest {

    @Test
    void shouldGenerateNotification() {

        NotificationService service =
                new NotificationService(
                        new ConsoleNotificationStrategy()
                );

        Notification notification =
                service.notifyMissionUpdate(
                        "Mission Updated"
                );

        assertEquals(
                "Mission Updated",
                notification.getMessage()
        );
    }
}