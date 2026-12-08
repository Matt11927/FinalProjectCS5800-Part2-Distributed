package controller;

import Infrastructure.MockSpaceXAdapter;
import Infrastructure.SpaceXApiAdapter;
import application.LaunchFacade;
import domain.Launch;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class LaunchController {

    private final LaunchFacade launchFacade =
            new LaunchFacade(new SpaceXApiAdapter());

    @GetMapping("/launches")
    public List<Launch> getLaunches() {
        return launchFacade.getLaunches();
    }

    @GetMapping("/launches/{id}")
    public Launch getLaunchById(
            @PathVariable String id) {

        return launchFacade.getLaunchById(id);
    }
}