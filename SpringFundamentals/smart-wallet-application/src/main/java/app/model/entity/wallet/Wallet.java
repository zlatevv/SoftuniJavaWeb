package app.model.entity.wallet;

import jakarta.persistence.*;
import lombok.*;
import app.model.enums.wallet.WalletStatus;
import app.model.entity.user.User;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Currency;
import java.util.UUID;

@Entity
@Table(name = "wallet")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Wallet {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private User owner;

    @Enumerated(EnumType.STRING)
    private WalletStatus status;

    private BigDecimal balance;

    private Currency currency;

    private LocalDateTime createdOn;
    private LocalDateTime updatedOn;
}
