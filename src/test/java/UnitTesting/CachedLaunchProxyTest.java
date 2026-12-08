package UnitTesting;

import Infrastructure.CachedLaunchProxy;
import Infrastructure.MockSpaceXAdapter;
import Infrastructure.SpaceXAdapter;
import domain.Launch;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CachedLaunchProxyTest {

    @Test
    void shouldReturnLaunches() {

        SpaceXAdapter adapter =
                new MockSpaceXAdapter();

        CachedLaunchProxy proxy =
                new CachedLaunchProxy(adapter);

        List<Launch> launches =
                proxy.fetchLaunches();

        assertNotNull(launches);
        assertEquals(2, launches.size());
    }

    @Test
    void shouldReturnCachedResult() {

        SpaceXAdapter adapter =
                new MockSpaceXAdapter();

        CachedLaunchProxy proxy =
                new CachedLaunchProxy(adapter);

        List<Launch> firstCall =
                proxy.fetchLaunches();

        List<Launch> secondCall =
                proxy.fetchLaunches();

        assertSame(
                firstCall,
                secondCall
        );
    }
}