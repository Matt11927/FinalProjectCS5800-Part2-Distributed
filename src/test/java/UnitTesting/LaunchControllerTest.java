package UnitTesting;

import controller.LaunchController;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class LaunchControllerTest {

    @Test
    void shouldCreateController() {

        LaunchController controller =
                new LaunchController();

        assertNotNull(controller);
    }

}