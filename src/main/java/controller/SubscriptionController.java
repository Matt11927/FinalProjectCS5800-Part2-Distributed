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
    public void createSubscription(
            @RequestBody Subscription subscription) {

        service.createSubscription(subscription);
    }

    @GetMapping("/subscriptions")
    public List<Subscription> getSubscriptions() {

        return service.getSubscriptions();
    }
}