package Infrastructure;

import domain.Launch;

import java.util.List;

public interface SpaceXAdapter {

    List<Launch> fetchLaunches();

}