package app.model.entity.user;

import jakarta.persistence.*;
import lombok.*;
import app.model.enums.user.Country;
import app.model.enums.user.UserRole;
import app.model.entity.subscription.Subscription;
import app.model.entity.wallet.Wallet;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "user")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String username;

    private String firstName;

    private String lastName;

    private String profilePicture;

    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    @Enumerated(EnumType.STRING)
    private Country country;

    private boolean isActive;

    private LocalDateTime createdOn;

    private LocalDateTime updatedOn;

    @OneToMany(mappedBy = "owner")
    private List<Subscription> subscriptions = new ArrayList<>();

    @OneToMany(mappedBy = "owner")
    private List<Wallet> wallets = new ArrayList<>();
}
