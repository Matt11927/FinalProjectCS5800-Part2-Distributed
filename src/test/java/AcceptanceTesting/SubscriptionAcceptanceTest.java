package AcceptanceTesting;

import app.SpaceMissionTrackerApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(
        classes = SpaceMissionTrackerApplication.class
)
@AutoConfigureMockMvc
public class SubscriptionAcceptanceTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldCreateSubscription()
            throws Exception {

        mockMvc.perform(
                        post("/subscriptions")
                                .contentType(
                                        MediaType.APPLICATION_JSON)
                                .content("""
                                {
                                  "id":"100",
                                  "launchId":"1213",
                                  "status":"ACTIVE"
                                }
                                """))
                .andExpect(status().isOk());
    }

    @Test
    void shouldViewSubscriptions()
            throws Exception {

        mockMvc.perform(
                        get("/subscriptions"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldRemoveSubscription()
            throws Exception {

        mockMvc.perform(
                        delete("/subscriptions/100"))
                .andExpect(status().isOk());
    }
}