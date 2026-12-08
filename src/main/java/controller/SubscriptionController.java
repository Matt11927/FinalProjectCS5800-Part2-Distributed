package controller;

import application.SubscriptionService;
import domain.Subscription;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SubscriptionController {

    private final SubscriptionService service =
            new SubscriptionService();

    @PostMapping("/subscriptions")
    public Subscription createSubscription(
            @RequestBody Subscription subscription) {

        System.out.println("POST RECEIVED");

        service.createSubscription(subscription);

        System.out.println(
                service.getSubscriptions().size()
        );

        return subscription;
    }

    @GetMapping("/subscriptions")
    public List<Subscription> getSubscriptions() {

        return service.getSubscriptions();
    }



}