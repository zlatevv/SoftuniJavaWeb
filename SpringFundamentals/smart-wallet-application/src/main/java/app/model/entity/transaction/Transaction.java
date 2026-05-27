package app.model.entity.transaction;

import jakarta.persistence.*;
import lombok.*;
import app.model.enums.transaction.TransactionStatus;
import app.model.enums.transaction.TransactionType;
import app.model.entity.user.User;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Currency;
import java.util.UUID;

@Entity
@Table(name = "transaction")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private User owner;

    private String sender;
    private String receiver;
    private BigDecimal amount;
    private BigDecimal balanceLeft;
    private Currency currency;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    private String description;

    private String failureReason;

    private LocalDateTime createdOn;
}
