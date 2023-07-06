package com.example.demo.controllers;

import com.example.demo.domain.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    private UserService userService;
    private PasswordEncoder passwordEncoder;

    @Autowired
    public UserController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("user", new User());
        return "login";  // name of the login page view
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new User());
        return "register";  // name of the registration page view
    }

    @PostMapping("/register")
    public String registerNewUser(@ModelAttribute User user, Model model) {
        User registeredUser = userService.saveUser(user);
        System.out.println("Registered user: " + registeredUser.getUsername());
        if (registeredUser != null) {
            model.addAttribute("message", "User registered successfully. You can now log in.");
        } else {
            model.addAttribute("message", "Registration failed. Please try again.");
        }
        return "redirect:/login";
    }



    // TODO: Implement other user-related actions (e.g. logging out)
}
