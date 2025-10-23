package com.example.demo.controller;

import com.example.demo.entity.AppUser;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;

    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @PostMapping
    public String createUser(@RequestBody AppUser user) {
        userService.putUserInCache(user);  // put user into cache → triggers write-through to DB
        return "User saved successfully via write-through!";
    }

    @GetMapping("/{id}")
    public AppUser getUser(@PathVariable Long id) {
        System.out.println("==========User is going to be retrieved from cache==========");
        return userService.getUserFromCache(id);
    }

    @PostMapping("/db")
    public String createUserDb(@RequestBody AppUser user) {
        AppUser savedUser = userRepository.save(user);  // save to DB
        return "User saved to database only";
    }

    @GetMapping("/{id}/db")
    public AppUser getUsersDb(@PathVariable Long id) {
        System.out.println("==========User fetched from database==========");
        return userRepository.findById(id).orElse(null);
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello";
    }
}