package UnitTesting;

import Infrastructure.RabbitMQConnectionManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RabbitMQConnectionManagerTest {

    @Test
    void shouldReturnSameInstance() {

        RabbitMQConnectionManager instance1 =
                RabbitMQConnectionManager.getInstance();

        RabbitMQConnectionManager instance2 =
                RabbitMQConnectionManager.getInstance();

        assertSame(instance1, instance2);
    }
}