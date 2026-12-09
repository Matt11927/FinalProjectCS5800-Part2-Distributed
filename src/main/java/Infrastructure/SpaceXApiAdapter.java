package Infrastructure;

import domain.Launch;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class SpaceXApiAdapter implements SpaceXAdapter {

    private static final String SPACEX_URL = "https://api.spacexnow.com/v6/missions/upcoming";

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public List<Launch> fetchLaunches() {

        List<Launch> launches = new ArrayList<>();

        Object[] response = restTemplate.getForObject( SPACEX_URL, Object[].class );

        if (response == null) { return launches; }

        for ( Object obj : response ) {
            Map<?, ?> launchData = ( Map<?, ?> ) obj;

            String launchId = String.valueOf( launchData.get( "id" ) );

            String missionName = String.valueOf( launchData.get( "title" ) );

            String launchDate = String.valueOf( launchData.get( "timestamp" ) );

            launches.add( new Launch( launchId, missionName, launchDate, "Upcoming" ) );
        }
        return launches;

    }
}