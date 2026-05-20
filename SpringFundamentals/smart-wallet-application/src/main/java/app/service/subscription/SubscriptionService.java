package app.service.subscription;

import app.model.entity.subscription.Subscription;
import app.model.entity.user.User;
import app.model.enums.subscription.SubscriptionPeriod;
import app.model.enums.subscription.SubscriptionType;
import app.repository.subscription.SubscriptionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class SubscriptionService {
    private final SubscriptionRepository subscriptionRepository;

    public SubscriptionService(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    public Subscription createDefaultSubscription(User user) {
        Subscription subscription = Subscription.builder()
                .owner(user)
                .createdOn(LocalDateTime.now())
                .period(SubscriptionPeriod.MONTHLY)
                .completedOn(LocalDateTime.now().plusMonths(1))
                .renewalAllowed(true)
                .type(SubscriptionType.DEFAULT)
                .price(BigDecimal.valueOf(0.00))
                .build();

        subscriptionRepository.save(subscription);

        return subscription;
    }
}
