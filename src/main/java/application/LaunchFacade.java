package application;

import Infrastructure.SpaceXAdapter;
import domain.Launch;

import java.util.List;

public class LaunchFacade {

    private final SpaceXAdapter adapter;

    public LaunchFacade(SpaceXAdapter adapter) {
        this.adapter = adapter;
    }

    public List<Launch> getLaunches() {
        return adapter.fetchLaunches();
    }

    public Launch getLaunchById(String id) {

        return adapter.fetchLaunches()
                .stream()
                .filter(launch -> launch.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}