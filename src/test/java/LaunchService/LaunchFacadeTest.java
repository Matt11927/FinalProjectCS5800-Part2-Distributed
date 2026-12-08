package LaunchService;


import Infrastructure.MockSpaceXAdapter;
import Infrastructure.SpaceXAdapter;
import application.LaunchFacade;
import domain.Launch;
import org.junit.jupiter.api.Test;


import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LaunchFacadeTest {
    private final SpaceXAdapter adapter = new MockSpaceXAdapter();
    @Test
    void shouldReturnLaunches() {

        LaunchFacade facade = new LaunchFacade(adapter);

        List<Launch> launches = facade.getLaunches();

        assertNotNull(launches);
        assertEquals(2, launches.size());
    }

    @Test
    void shouldContainMissionName() {

        LaunchFacade facade = new LaunchFacade(adapter);

        Launch launch = facade.getLaunches().get(0);

        assertEquals(
                "Starlink Mission",
                launch.getMissionName()
        );
    }

    @Test
    void shouldReturnUpcomingStatus() {

        LaunchFacade facade = new LaunchFacade(adapter);

        Launch launch = facade.getLaunches().get(0);

        assertEquals(
                "Upcoming",
                launch.getStatus()
        );
    }
}