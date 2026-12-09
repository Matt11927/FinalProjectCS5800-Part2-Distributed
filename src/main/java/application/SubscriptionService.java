package application;

import domain.Subscription;

import java.util.ArrayList;
import java.util.List;

public class SubscriptionService {

    private static final List<Subscription> subscriptions = new ArrayList<>();

    public void createSubscription( Subscription subscription ) {
        subscriptions.add( subscription );
    }

    public List<Subscription> getSubscriptions() { return new ArrayList<>( subscriptions ); }

    public boolean removeSubscription( String subscriptionId ) {
        return subscriptions.removeIf( subscription -> subscription.getSubscriptionId().equals( subscriptionId ) );

    }

    public void clearSubscriptions() { subscriptions.clear(); }

}