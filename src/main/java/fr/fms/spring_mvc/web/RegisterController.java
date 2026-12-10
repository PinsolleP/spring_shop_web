package fr.fms.spring_mvc.web;

import fr.fms.spring_mvc.services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegisterController {

    private final UserService userService;

    public RegisterController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String username,
            @RequestParam String password,
            Model model) {

        if (username.isBlank() || password.isBlank()) {
            model.addAttribute("error", "Tous les champs sont obligatoires.");
            return "register";
        }

        if (!userService.register(username, password)) {
            model.addAttribute("error", "Ce nom d'utilisateur existe déjà.");
            return "register";
        }

        model.addAttribute("success", "Votre compte a été créé. Vous pouvez vous connecter.");
        return "login";
    }
}
