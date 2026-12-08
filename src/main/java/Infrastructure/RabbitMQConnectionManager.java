package Infrastructure;

public class RabbitMQConnectionManager {

    private static RabbitMQConnectionManager instance;

    private RabbitMQConnectionManager() {
    }

    public static RabbitMQConnectionManager getInstance() {

        if (instance == null) {
            instance = new RabbitMQConnectionManager();
        }

        return instance;
    }
}