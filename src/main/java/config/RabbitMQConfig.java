package config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String missionQueueName = "mission-updates";

    @Bean
    public Queue missionQueue() { return new Queue( missionQueueName ); }
}