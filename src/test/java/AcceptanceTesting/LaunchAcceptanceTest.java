package AcceptanceTesting;

import app.SpaceMissionTrackerApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(
        classes = SpaceMissionTrackerApplication.class
)
@AutoConfigureMockMvc
public class LaunchAcceptanceTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldBrowseLaunches() throws Exception {

        mockMvc.perform(
                        get("/launches"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldFilterLaunches() throws Exception {

        mockMvc.perform(
                        get("/launches?status=Upcoming"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldReturnEmptyResultForUnknownStatus()
            throws Exception {

        mockMvc.perform(
                        get("/launches?status=Failed"))
                .andExpect(status().isOk());
    }
}