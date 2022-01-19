package ru.kata.spring.boot_security.demo.configs.controller;

import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.kata.spring.boot_security.demo.configs.entity.Role;
import ru.kata.spring.boot_security.demo.configs.entity.UserDetails;
import ru.kata.spring.boot_security.demo.configs.service.UserService;

@Controller
public class PublicAuthorizationController {

    UserService userService;


    public PublicAuthorizationController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String one() {
        return "public/login";
    }

    @GetMapping("/registration")
    public String two() {
        return "public/registration";
    }

    @PostMapping("/registration")
    public String three(@RequestParam String name,
                        @RequestParam String email,
                        @RequestParam String password) {
        UserDetails user = new UserDetails(name, email, password, Role.USER);
        userService.save(user);
        return "redirect:/login";
    }

}
