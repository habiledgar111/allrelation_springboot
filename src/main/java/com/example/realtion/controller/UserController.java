package com.example.realtion.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.realtion.model.User;
import com.example.realtion.service.UserService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/users")
public class UserController {
    
    private UserService userService;

    // @GetMapping("/{id}")
    // public User getUserById(@PathVariable Long id) {
    //     // Implementation to retrieve user by ID
    //     return userService.getUserById(id);
    // }
}
