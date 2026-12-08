package application;

import domain.MissionUpdateEvent;

import java.util.ArrayList;
import java.util.List;

public class MissionEventPublisher {

    private final List<MissionObserver> observers =
            new ArrayList<>();

    public void attach(
            MissionObserver observer) {

        observers.add(observer);
    }

    public void publish(
            MissionUpdateEvent event) {

        for (MissionObserver observer : observers) {
            observer.update(event);
        }
    }
}