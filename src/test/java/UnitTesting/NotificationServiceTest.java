package UnitTesting;

import application.NotificationService;
import domain.Notification;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NotificationServiceTest {

    @Test
    void shouldGenerateNotification() {

        NotificationService service =
                new NotificationService();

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