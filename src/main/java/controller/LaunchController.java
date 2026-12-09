package controller;


import Infrastructure.CachedLaunchProxy;
import Infrastructure.SpaceXApiAdapter;
import application.LaunchFacade;
import domain.Launch;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class LaunchController {

    private final LaunchFacade launchFacade = new LaunchFacade( new CachedLaunchProxy( new SpaceXApiAdapter() ) );

    @GetMapping( "/launches" )
    public List<Launch> getLaunches( @RequestParam( required = false ) String LaunchStatus ) {

        if ( LaunchStatus != null ) {
            return launchFacade.getLaunchesByStatus( LaunchStatus );
        }
        return launchFacade.getLaunches();
    }
}