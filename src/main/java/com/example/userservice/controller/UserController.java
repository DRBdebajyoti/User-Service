package com.example.userservice.controller;

import com.example.userservice.dto.AuthResponse;
import com.example.userservice.dto.LoginRequest;
import com.example.userservice.entity.User;
import com.example.userservice.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ✅ REGISTER
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.registerUser(user);
    }

    // ✅ LOGIN
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        String token = userService.loginUser(request.getEmail(), request.getPassword());
        return new AuthResponse(token);
    }

    // ✅ GET USER (Protected)
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id, Authentication authentication) {

        String emailFromToken = authentication.getName();

        User user = userService.getUserById(id);

        boolean isAdmin = authentication.getAuthorities()
                .stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        // Allow if same user OR admin
        if (!user.getEmail().equals(emailFromToken) && !isAdmin) {
            throw new RuntimeException("Access Denied");
        }

        return user;
    }
}