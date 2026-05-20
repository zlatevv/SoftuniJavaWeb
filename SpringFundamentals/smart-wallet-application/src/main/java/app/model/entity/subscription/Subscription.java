package app.model.entity.subscription;

import jakarta.persistence.*;
import lombok.*;
import app.model.enums.subscription.SubscriptionPeriod;
import app.model.enums.subscription.SubscriptionStatus;
import app.model.enums.subscription.SubscriptionType;
import app.model.entity.user.User;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "subscription")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Subscription {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private User owner;

    @Enumerated(EnumType.STRING)
    private SubscriptionStatus status;

    @Enumerated(EnumType.STRING)
    private SubscriptionPeriod period;

    @Enumerated(EnumType.STRING)
    private SubscriptionType type;

    private BigDecimal price;

    private boolean renewalAllowed;

    private LocalDateTime createdOn;

    private LocalDateTime completedOn;
}
