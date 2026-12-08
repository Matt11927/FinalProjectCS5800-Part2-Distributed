package app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan({
        "controller",
        "application",
        "config",
        "Infrastructure"
})
public class SpaceMissionTrackerApplication {

    public static void main(String[] args) {

        SpringApplication.run(
                SpaceMissionTrackerApplication.class,
                args
        );
    }
}