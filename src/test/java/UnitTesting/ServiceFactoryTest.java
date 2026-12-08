package UnitTesting;

import factory.ServiceFactory;
import Strategy.NotificationStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServiceFactoryTest {

    @Test
    void shouldCreateNotificationStrategy() {

        NotificationStrategy strategy =
                ServiceFactory.createNotificationStrategy();

        assertNotNull(strategy);
    }
}