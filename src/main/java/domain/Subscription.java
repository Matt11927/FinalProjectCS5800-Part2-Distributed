package domain;

public class Subscription {

    private String id;
    private String launchId;
    private String status;

    public Subscription() {
    }

    public Subscription(
            String id,
            String launchId,
            String status) {

        this.id = id;
        this.launchId = launchId;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getLaunchId() {
        return launchId;
    }

    public String getStatus() {
        return status;
    }
}