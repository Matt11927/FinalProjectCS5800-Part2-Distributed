package Infrastructure;

import domain.Launch;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class SpaceXApiAdapter implements SpaceXAdapter {

    private static final String SPACEX_URL =
            "https://api.spacexnow.com/v6/missions/upcoming";

    @Override
    public List<Launch> fetchLaunches() {

        RestTemplate restTemplate =
                new RestTemplate();

        List<Launch> launches =
                new ArrayList<>();

        Object[] response =
                restTemplate.getForObject(
                        SPACEX_URL,
                        Object[].class
                );

        if (response == null) {
            return launches;
        }

        for (Object obj : response) {

            Map<?, ?> launchData =
                    (Map<?, ?>) obj;

            launches.add(
                    new Launch(
                            String.valueOf(
                                    launchData.get("id")
                            ),
                            String.valueOf(
                                    launchData.get("title")
                            ),
                            String.valueOf(
                                    launchData.get("timestamp")
                            ),
                            "Upcoming"
                    )
            );
        }

        return launches;
    }
}