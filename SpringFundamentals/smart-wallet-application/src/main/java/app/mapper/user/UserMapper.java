package app.mapper.user;

import app.mapper.subscription.SubscriptionMapper;
import app.mapper.wallet.WalletMapper;
import app.model.dto.subscription.SubscriptionDto;
import app.model.dto.user.RegisterRequest;
import app.model.dto.user.UserDto;
import app.model.dto.wallet.WalletDto;
import app.model.entity.user.User;
import app.model.enums.user.UserRole;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
public class UserMapper {
    public static User toUserEntity(RegisterRequest registerRequest) {
        if  (registerRequest == null) {
            return null;
        }
        return User.builder()
                .username(registerRequest.getUsername())
                .password(registerRequest.getPassword())
                .country(registerRequest.getCountry())
                .role(UserRole.USER)
                .isActive(true)
                .createdOn(LocalDateTime.now())
                .updatedOn(LocalDateTime.now())
                .build();
    }

    public static UserDto toUserDto(User user) {
        if (user == null) {
            return null;
        }

        List<SubscriptionDto> subscriptionDtos = user.getSubscriptions()
                .stream().map(SubscriptionMapper::toSubscriptionDto)
                .toList();

        List<WalletDto> walletDtos = user.getWallets()
                .stream().map(WalletMapper::toWalletDto)
                .toList();

        return UserDto.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .username(user.getUsername())
                .password(user.getPassword())
                .country(user.getCountry())
                .role(user.getRole())
                .isActive(user.isActive())
                .createdOn(user.getCreatedOn())
                .updatedOn(user.getUpdatedOn())
                .email(user.getEmail())
                .profilePicture(user.getProfilePicture())
                .subscriptions(subscriptionDtos)
                .wallets(walletDtos)
                .build();
    }
}
