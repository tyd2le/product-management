package com.example.productmanagement.controller;

import com.example.productmanagement.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    private final UserService userService;

    public TestController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/add-user")
    public String addUser() {
        userService.register("testUser2", "1234");
        return "Пользователь создан через service";
    }

    @GetMapping("/users")
    public Object getUsers() {
        return userService.getAllUsers();
    }
}