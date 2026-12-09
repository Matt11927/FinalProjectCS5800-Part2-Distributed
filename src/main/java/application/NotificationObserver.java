package application;

import domain.MissionUpdateEvent;

public class NotificationObserver implements MissionObserver {

    private MissionUpdateEvent currentEvent;

    @Override
    public void updateEvent( MissionUpdateEvent event ) {
        this.currentEvent = event;
    }

    public MissionUpdateEvent getCurrentEvent() { return currentEvent; }

}

