package UnitTesting;

import Infrastructure.RabbitMQPublisher;
import application.MissionEventPublisher;
import application.NotificationObserver;
import domain.MissionUpdateEvent;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MissionEventPublisherTest {

    @Test
    void shouldNotifyObservers() {

        MissionEventPublisher publisher =
                new MissionEventPublisher();

        NotificationObserver observer =
                new NotificationObserver();

        publisher.attach(observer);

        MissionUpdateEvent event =
                new MissionUpdateEvent(
                        "Starlink Mission"
                );

        publisher.publish(event);

        assertEquals(
                "Starlink Mission",
                observer.getLastEvent()
                        .getMissionName()
        );
    }
}