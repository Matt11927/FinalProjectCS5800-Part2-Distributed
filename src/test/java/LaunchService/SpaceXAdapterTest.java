package LaunchService;

import Infrastructure.MockSpaceXAdapter;
import Infrastructure.SpaceXAdapter;
import domain.Launch;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SpaceXAdapterTest {

    @Test
    void shouldReturnLaunches() {

        SpaceXAdapter adapter = new MockSpaceXAdapter();

        List<Launch> launches = adapter.fetchLaunches();

        assertNotNull(launches);
        assertFalse(launches.isEmpty());
    }

    @Test
    void shouldContainTwoLaunches() {

        SpaceXAdapter adapter = new MockSpaceXAdapter();

        List<Launch> launches = adapter.fetchLaunches();

        assertEquals(2, launches.size());
    }

    @Test
    void shouldContainStarlinkMission() {

        SpaceXAdapter adapter = new MockSpaceXAdapter();

        List<Launch> launches = adapter.fetchLaunches();

        assertEquals(
                "Starlink Mission",
                launches.get(0).getMissionName()
        );
    }
}