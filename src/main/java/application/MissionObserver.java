package application;

import domain.MissionUpdateEvent;

public interface MissionObserver {
    void updateEvent( MissionUpdateEvent event );

}