package controller;

import Infrastructure.RabbitMQPublisher;
import application.MissionEventPublisher;
import application.NotificationObserver;
import domain.MissionUpdateEvent;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {

    private final RabbitMQPublisher publisher;

    public NotificationController( RabbitMQPublisher publisher ) {
        this.publisher = publisher;

    }

    @PostMapping("/notify")
    public String notifyMission( @RequestParam String missionName ) {
        MissionEventPublisher eventPublisher = new MissionEventPublisher( publisher );

        NotificationObserver observer = new NotificationObserver();

        eventPublisher.addObserver(observer);

        eventPublisher.publish( new MissionUpdateEvent( missionName ) );

        return "Mission notification sent: " + missionName;
    }
}