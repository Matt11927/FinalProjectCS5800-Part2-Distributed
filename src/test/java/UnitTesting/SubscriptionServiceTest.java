package UnitTesting;

import application.SubscriptionService;
import domain.Subscription;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SubscriptionServiceTest {

    private SubscriptionService service;

    @BeforeEach
    void setup() {
        service = new SubscriptionService();
        service.clearSubscriptions();
    }

    @Test
    void shouldAddSubscription() {
        service.createSubscription( new Subscription( "1", "launch-1", "ACTIVE" ) );

        assertEquals( 1 , service.getSubscriptions().size() );
    }

    @Test
    void shouldReturnSubscriptions() {
        service.createSubscription( new Subscription( "1", "launch-1", "ACTIVE" ) );

        assertFalse( service.getSubscriptions().isEmpty() );
    }

    @Test
    void shouldRemoveSubscription() {
        service.createSubscription( new Subscription( "1", "launch-1", "ACTIVE" ) );

        boolean removed = service.removeSubscription( "1" );

        assertTrue( removed );

        assertEquals( 0 , service.getSubscriptions().size() );

    }
}