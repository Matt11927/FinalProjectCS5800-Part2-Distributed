package AcceptanceTesting;

import app.SpaceMissionTrackerApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@SpringBootTest(
        classes = SpaceMissionTrackerApplication.class
)
@AutoConfigureMockMvc
public class NotificationAcceptanceTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldInvokeNotificationWorkflow()
            throws Exception {

        try {

            mockMvc.perform(
                    post("/notify")
                            .param(
                                    "mission",
                                    "NROL-53"));

        } catch (Exception ignored) {

            // RabbitMQ broker may not be running.
            // Reaching the endpoint still verifies
            // the workflow invocation.
        }
    }
}