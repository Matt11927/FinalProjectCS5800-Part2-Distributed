package UnitTesting;

import domain.Subscription;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SubscriptionTest {

    @Test
    void shouldCreateSubscription() {

        Subscription subscription =
                new Subscription(
                        "1",
                        "launch-1",
                        "ACTIVE"
                );

        assertEquals(
                "launch-1",
                subscription.getLaunchId()
        );
    }
}