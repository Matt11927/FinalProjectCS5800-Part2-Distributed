package application;

import Infrastructure.SpaceXAdapter;
import domain.Launch;

import java.util.List;

public class LaunchFacade {

    private final SpaceXAdapter adapter;

    public LaunchFacade( SpaceXAdapter adapter ) {
        this.adapter = adapter;
    }

    public List<Launch> getLaunches() { return adapter.fetchLaunches(); }

    public List<Launch> getLaunchesByStatus( String launchStatus ) {

        return adapter.fetchLaunches().stream()
                .filter( launch -> launch.getLaunchStatus().equalsIgnoreCase( launchStatus ) ).toList();
    }

    public Launch getLaunchById( String launchId ) {

        return adapter.fetchLaunches().stream()
                .filter( launch -> launch.getLaunchId().equals( launchId ) ).findFirst().orElse( null );
    }
}