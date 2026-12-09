package domain;

public class Subscription {

    private String subscriptionId;
    private String launchId;
    private String subscriptionStatus;

    public Subscription() {}

    public Subscription( String subscriptionId, String launchId, String subscriptionStatus) {
        this.subscriptionId = subscriptionId;
        this.launchId = launchId;
        this.subscriptionStatus = subscriptionStatus;
    }

    public void setSubscriptionId( String subscriptionId ) { this.subscriptionId = subscriptionId; }

    public void setLaunchId( String launchId ) { this.launchId = launchId; }

    public void setSubscriptionStatus(String subscriptionStatus) {
        this.subscriptionStatus = subscriptionStatus;
    }


    public String getSubscriptionId() { return subscriptionId; }

    public String getLaunchId() { return launchId; }

    public String getSubscriptionStatus() {
        return subscriptionStatus;
    }

}