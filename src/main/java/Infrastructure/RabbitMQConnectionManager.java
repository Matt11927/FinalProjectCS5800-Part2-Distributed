package Infrastructure;

public class RabbitMQConnectionManager {

    private static RabbitMQConnectionManager instance;

    private int publishedEvents;

    private RabbitMQConnectionManager() {}

    public static RabbitMQConnectionManager getInstance() {
        if (instance == null) {
            instance = new RabbitMQConnectionManager();
        }
        return instance;
    }

    public void recordPublishedEvent() {
        publishedEvents++;
    }

    public int getPublishedEvents() {
        return publishedEvents;
    }
}

