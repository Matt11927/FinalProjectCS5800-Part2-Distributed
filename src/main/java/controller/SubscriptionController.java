package controller;

import application.SubscriptionService;
import domain.Subscription;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SubscriptionController {

    private final SubscriptionService subscriptionService = new SubscriptionService();

    @PostMapping("/subscriptions")
    public Subscription createSubscription( @RequestBody Subscription subscription ) {
        subscriptionService.createSubscription( subscription );
        return subscription;

    }

    @GetMapping("/subscriptions")
    public List<Subscription> getSubscriptions() {
        return subscriptionService.getSubscriptions();

    }

    @DeleteMapping("/subscriptions/{id}")
    public String removeSubscription( @PathVariable( "id" ) String subscriptionId ) {

        boolean removed = subscriptionService.removeSubscription( subscriptionId );

        if (removed) {
        return "Subscription removed";
        }

        return "Subscription not found";
    }
}