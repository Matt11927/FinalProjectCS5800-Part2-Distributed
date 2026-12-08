package application;

import domain.Launch;

import java.util.List;

public class LaunchFacade {

    public List<Launch> getLaunches() {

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