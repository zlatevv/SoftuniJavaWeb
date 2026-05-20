package app.mapper.subscription;

import app.model.dto.subscription.SubscriptionDto;
import app.model.entity.subscription.Subscription;

public class SubscriptionMapper {
    public static SubscriptionDto toSubscriptionDto(Subscription subscription) {
        if (subscription == null) {
            return null;
        }

        return SubscriptionDto.builder()
                .id(subscription.getId())
                .period(subscription.getPeriod())
                .price(subscription.getPrice())
                .type(subscription.getType())
                .owner(subscription.getOwner())
                .status(subscription.getStatus())
                .completedOn(subscription.getCompletedOn())
                .createdOn(subscription.getCreatedOn())
                .renewalAllowed(subscription.isRenewalAllowed())
                .build();
    }
}
