package com.example.productmanagement.controller;

import com.example.productmanagement.dto.LoginRequest;
import com.example.productmanagement.dto.RegisterRequest;
import com.example.productmanagement.entity.User;
import com.example.productmanagement.entity.Role;
import com.example.productmanagement.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public User login(@RequestBody LoginRequest request) {
        return userService.login(
                request.getUsername(),
                request.getPassword()
        );
    }

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return userService.register(
                request.getUsername(),
                request.getPassword()
        );
    }

    @PutMapping("/role")
    public User changeRole(@RequestParam Long userId,
                        @RequestParam Role role) {
        return userService.changeRole(userId, role);
    }
}