package app.service.user;

import app.exception.user.PasswordsDoNotMatchException;
import app.exception.user.UserAlreadyExistsException;
import app.exception.user.UserDoesNotExistException;
import app.exception.user.UsernameNotFoundException;
import app.mapper.user.UserMapper;
import app.model.dto.user.LoginRequest;
import app.model.dto.user.RegisterRequest;
import app.model.dto.user.UserDto;
import app.model.entity.subscription.Subscription;
import app.model.entity.user.User;
import app.model.entity.wallet.Wallet;
import app.repository.user.UserRepository;
import app.service.subscription.SubscriptionService;
import app.service.wallet.WalletService;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final SubscriptionService subscriptionService;
    private final WalletService walletService;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, SubscriptionService subscriptionService, WalletService walletService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.subscriptionService = subscriptionService;
        this.walletService = walletService;
    }

    @Transactional
    public UserDto register(RegisterRequest registerRequest) {
        userRepository.findByUsername(registerRequest.getUsername()).ifPresent(user -> {
            throw new UserAlreadyExistsException("User already exists!");
        });

        registerRequest.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        User user = UserMapper.toUserEntity(registerRequest);

        Subscription subscription = subscriptionService.createDefaultSubscription(user);
        user.setSubscriptions(List.of(subscription));

        Wallet wallet = walletService.createDefaultWallet(user);
        user.setWallets(List.of(wallet));

        userRepository.save(user);
        return UserMapper.toUserDto(user);
    }

    public User login(LoginRequest loginRequest) {
        Optional<User> optionalUser = userRepository.findByUsername(loginRequest.getUsername());
        if (optionalUser.isEmpty()) {
            throw new UsernameNotFoundException("User not found!");
        }

        User user = optionalUser.get();

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new PasswordsDoNotMatchException("Wrong password!");
        }

        return user;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }
    public User findById(UUID id) {
        return userRepository.findById(id).orElseThrow(() -> new UserDoesNotExistException("User doesn't exist!"));
    }
}
