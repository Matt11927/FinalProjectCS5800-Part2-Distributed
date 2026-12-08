package Infrastructure;

import domain.Launch;

import java.util.List;

public class CachedLaunchProxy implements SpaceXAdapter {

    private final SpaceXAdapter adapter;

    private List<Launch> cache;

    public CachedLaunchProxy(
            SpaceXAdapter adapter) {

        this.adapter = adapter;
    }

    @Override
    public List<Launch> fetchLaunches() {

        if (cache == null) {
            cache = adapter.fetchLaunches();
        }

        return cache;
    }
}