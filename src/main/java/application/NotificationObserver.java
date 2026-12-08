package application;

import domain.MissionUpdateEvent;

public class NotificationObserver
        implements MissionObserver {

    private MissionUpdateEvent lastEvent;

    @Override
    public void update(
            MissionUpdateEvent event) {

        this.lastEvent = event;
    }

    public MissionUpdateEvent getLastEvent() {
        return lastEvent;
    }
}