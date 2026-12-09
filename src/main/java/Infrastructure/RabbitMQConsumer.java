package Infrastructure;

import application.NotificationService;
import config.RabbitMQConfig;
import domain.Notification;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQConsumer {

    private final NotificationService notificationService = new NotificationService();

    @RabbitListener( queues = RabbitMQConfig.missionQueueName )
    public void receive( String message ) {
        Notification notification = notificationService.notifyMissionUpdate( message );
    }
}