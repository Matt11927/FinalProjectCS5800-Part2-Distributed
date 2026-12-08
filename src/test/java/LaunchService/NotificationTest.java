package LaunchService;

import domain.Notification;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NotificationTest {

    @Test
    void shouldCreateNotification() {

        Notification notification =
                new Notification("Mission Updated");

        assertEquals(
                "Mission Updated",
                notification.getMessage()
        );
    }
}