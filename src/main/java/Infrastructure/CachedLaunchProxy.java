package Infrastructure;

import domain.Launch;

import java.util.List;

public class CachedLaunchProxy implements SpaceXAdapter {

    private final SpaceXAdapter adapter;

    private List<Launch> cachedLaunches;

    public CachedLaunchProxy( SpaceXAdapter adapter ) {
        this.adapter = adapter;

    }

    @Override
    public List<Launch> fetchLaunches() {

        if (cachedLaunches == null) {
            cachedLaunches = adapter.fetchLaunches();
        }
        return cachedLaunches;
    }
}