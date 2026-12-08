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

    public void setId(String id) {
        this.id = id;
    }

    public void setLaunchId(String launchId) {
        this.launchId = launchId;
    }

    public void setStatus(String status) {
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