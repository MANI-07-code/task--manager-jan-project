package com.mani.taskmanager.controller;

import org.springframework.security.core.Authentication;
import com.mani.taskmanager.dto.LoginRequest;
import com.mani.taskmanager.model.User;
import com.mani.taskmanager.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/add")
    public User addUser(@RequestBody User user){

        return userService.saveUser(user);
    }

    @GetMapping("/all")
    public List<User> getAllUsers(){

        return userService.getAllUsers();
    }

    @PostMapping("/login")
    public String loginUser(
            @RequestBody LoginRequest loginRequest){

        return userService.loginUser(loginRequest);
    }

    @GetMapping("/me")
    public String currentUser(Authentication authentication){

        return authentication.getName();
    }

}
