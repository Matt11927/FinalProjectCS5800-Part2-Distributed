package application;

import Infrastructure.RabbitMQConnectionManager;
import Infrastructure.RabbitMQPublisher;
import domain.MissionUpdateEvent;

import java.util.ArrayList;
import java.util.List;

public class MissionEventPublisher {

    private final List<MissionObserver> observers = new ArrayList<>();

    private final RabbitMQConnectionManager manager = RabbitMQConnectionManager.getInstance();
    private RabbitMQPublisher publisher;

    public MissionEventPublisher() {}

    public MissionEventPublisher( RabbitMQPublisher publisher ) {
        this.publisher = publisher;
    }


    public void addObserver( MissionObserver observer ) {
        observers.add( observer );
    }



    public void publish(MissionUpdateEvent event) {
        manager.recordPublishedEvent();

        if ( publisher != null ) {
            publisher.publishMissionUpdate( event.getMissionName() );
        }

        for ( MissionObserver observer : observers ) {
            observer.updateEvent( event );
        }
    }


}