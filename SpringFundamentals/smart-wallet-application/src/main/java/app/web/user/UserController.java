package app.web.user;

import app.model.dto.user.LoginRequest;
import app.model.dto.user.RegisterRequest;
import app.model.entity.user.User;
import app.model.enums.user.Country;
import app.service.user.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.UUID;

@Controller
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public ModelAndView getLoginPage() {
        ModelAndView modelAndView = new ModelAndView();

        modelAndView.setViewName("login");
        modelAndView.addObject("loginData", new LoginRequest());
        return modelAndView;
    }
    @PostMapping("/login")
    public ModelAndView login(@ModelAttribute LoginRequest loginRequest, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return new ModelAndView("redirect:/users/login");
        }
        User user = userService.login(loginRequest);

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("home");
        modelAndView.addObject(user);

        return modelAndView;
    }
    @GetMapping("/register")
    public ModelAndView getRegisterPage() {
        ModelAndView modelAndView = new ModelAndView("register");
        modelAndView.addObject("registerData", RegisterRequest.builder().build());
        modelAndView.addObject("countries", Country.values());
        return modelAndView;
    }

    @PostMapping("/register")
    public ModelAndView register(@ModelAttribute RegisterRequest registerRequest, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return new ModelAndView("redirect:/users/register");
        }

        userService.register(registerRequest);

        return new ModelAndView("redirect:/users/home");
    }

    @GetMapping("/home")
    public ModelAndView getHomePage() {
        return new ModelAndView("home");
    }

    @GetMapping
    public ModelAndView getUsersPage() {
        return new ModelAndView("users");
    }

    @GetMapping("{id}/profile")
    public ModelAndView getProfileEditPage(@PathVariable UUID id) {
        User user = userService.findById(id);

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("profile-menu");
        modelAndView.addObject("user", user);
        return modelAndView;
    }
}
