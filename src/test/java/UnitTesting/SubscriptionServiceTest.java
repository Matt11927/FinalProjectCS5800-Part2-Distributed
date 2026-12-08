package UnitTesting;

import application.SubscriptionService;
import domain.Subscription;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SubscriptionServiceTest {

    @Test
    void shouldAddSubscription() {

        SubscriptionService service =
                new SubscriptionService();

        service.getSubscriptions().clear();

        service.createSubscription(
                new Subscription(
                        "1",
                        "launch-1",
                        "ACTIVE"
                )
        );

        assertEquals(
                1,
                service.getSubscriptions().size()
        );
    }

    @Test
    void shouldReturnSubscriptions() {

        SubscriptionService service =
                new SubscriptionService();

        service.getSubscriptions().clear();

        service.createSubscription(
                new Subscription(
                        "1",
                        "launch-1",
                        "ACTIVE"
                )
        );

        assertFalse(
                service.getSubscriptions().isEmpty()
        );
    }
}