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

    public List<Launch> getLaunchesByStatus(
            String status) {

        return adapter.fetchLaunches()
                .stream()
                .filter(launch ->
                        launch.getStatus()
                                .equalsIgnoreCase(status))
                .toList();
    }

    public Launch getLaunchById(String id) {

        return adapter.fetchLaunches()
                .stream()
                .filter(launch -> launch.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}