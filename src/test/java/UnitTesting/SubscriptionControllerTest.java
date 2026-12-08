package UnitTesting;

import controller.SubscriptionController;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class SubscriptionControllerTest {

    @Test
    void shouldCreateController() {

        SubscriptionController controller =
                new SubscriptionController();

        assertNotNull(controller);
    }

}
