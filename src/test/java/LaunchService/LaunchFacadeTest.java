package LaunchService;

import application.LaunchFacade;
import domain.Launch;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LaunchFacadeTest {

    @Test
    void shouldReturnLaunches() {

        LaunchFacade facade = new LaunchFacade();

        List<Launch> launches = facade.getLaunches();

        assertNotNull(launches);
        assertEquals(2, launches.size());
    }

    @Test
    void shouldContainMissionName() {

        LaunchFacade facade = new LaunchFacade();

        Launch launch = facade.getLaunches().get(0);

        assertEquals(
                "Starlink Mission",
                launch.getMissionName()
        );
    }

    @Test
    void shouldReturnUpcomingStatus() {

        LaunchFacade facade = new LaunchFacade();

        Launch launch = facade.getLaunches().get(0);

        assertEquals(
                "Upcoming",
                launch.getStatus()
        );
    }
}