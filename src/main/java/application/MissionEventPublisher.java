package application;

import Infrastructure.RabbitMQPublisher;
import domain.MissionUpdateEvent;

import java.util.ArrayList;
import java.util.List;

public class MissionEventPublisher {

    private final List<MissionObserver> observers =
            new ArrayList<>();

    private RabbitMQPublisher publisher;

    public MissionEventPublisher() {
    }

    public MissionEventPublisher(
            RabbitMQPublisher publisher) {

        this.publisher = publisher;
    }


    public void attach(
            MissionObserver observer) {

        observers.add(observer);
    }

    public void publish(
            MissionUpdateEvent event) {

        if (publisher != null) {
            publisher.publish(
                    event.getMissionName()
            );
        }

        for (MissionObserver observer : observers) {
            observer.update(event);
        }
    }
}