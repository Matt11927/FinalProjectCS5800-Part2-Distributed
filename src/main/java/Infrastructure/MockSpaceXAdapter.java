package Infrastructure;

import domain.Launch;

import java.util.List;

public class MockSpaceXAdapter implements SpaceXAdapter {

    @Override
    public List<Launch> fetchLaunches() {

        return List.of(
                new Launch(
                        "1",
                        "Starlink Mission",
                        "2027-01-15",
                        "Upcoming"
                ),
                new Launch(
                        "2",
                        "Falcon Heavy Mission",
                        "2027-03-10",
                        "Upcoming"
                )
        );
    }
}