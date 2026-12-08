package application;

import domain.Subscription;

import java.util.ArrayList;
import java.util.List;

public class SubscriptionService {

    private static final List<Subscription>
            subscriptions =
            new ArrayList<>();

    public void createSubscription(
            Subscription subscription) {

        subscriptions.add(subscription);
    }

    public List<Subscription>
    getSubscriptions() {

        return subscriptions;
    }

    public boolean removeSubscription(String id) {

        return subscriptions.removeIf(
                subscription ->
                        subscription.getId().equals(id)
        );
    }

    public void clearSubscriptions() {
        subscriptions.clear();
    }

}