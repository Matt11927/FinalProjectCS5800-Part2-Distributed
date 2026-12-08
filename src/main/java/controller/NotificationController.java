package controller;

import Infrastructure.RabbitMQPublisher;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {

    private final RabbitMQPublisher publisher;

    public NotificationController(
            RabbitMQPublisher publisher) {

        this.publisher = publisher;
    }

    @PostMapping("/notify")
    public String notifyMission(
            @RequestParam String mission) {

        publisher.publish(mission);

        return "Mission notification sent: "
                + mission;
    }
}