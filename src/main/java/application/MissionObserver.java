package application;

import domain.MissionUpdateEvent;

public interface MissionObserver {

    void update(MissionUpdateEvent event);

}