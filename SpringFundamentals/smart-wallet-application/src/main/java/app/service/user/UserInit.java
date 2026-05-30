package app.service.user;

import app.model.dto.user.RegisterRequest;
import app.model.entity.user.User;
import app.model.enums.user.Country;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class UserInit implements CommandLineRunner {
    private final UserService userService;

    public UserInit(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void run(String... args) throws Exception {
        List<User> userList = userService.findAll();

        if (!userList.isEmpty()) {
            return;
        }

        RegisterRequest registerRequest = RegisterRequest.builder()
                .username("admin")
                .password("password")
                .country(Country.BULGARIA)
                .build();

        userService.register(registerRequest);
        System.out.println("Registered default user");
    }
}
