package com.example.pp.app3.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.pp.app3.model.User;
import com.example.pp.app3.service.UserService;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/search/country")
    public List<User> getUsersByCountry(@RequestParam String country) {
        return userService.getUserByCountry(country);
    }

    @GetMapping("/search/firstname")
    public List<User> getUsersByFirstname(@RequestParam String firstname) {
        return userService.getUserByFirstname(firstname);
    }

    @GetMapping("/search/lastname")
    public List<User> getUsersByLastname(@RequestParam String lastname) {
        return userService.getUserByLastname(lastname);
    }
    
    @GetMapping("/search/age")
    public List<User> getUsersByAge(@RequestParam Integer age) { 
        return userService.getUsersByAge(age);
    }
    @GetMapping("/search/username-or-email")
    public User getUserByUsernameOrEmail(@RequestParam String username, @RequestParam String
email) {
        return userService.getUserByUsernameOrEmail(username, email);
    }
    @GetMapping("/search/all")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/search/username")
    public User getUserByUsername(@RequestParam String username) {
        return userService.getUserByUsername(username);
    }
    @GetMapping("/search/email")
    public User getUserByEmail(@RequestParam String email) {
        return userService.getUserByEmail(email);
    }
    @GetMapping("/search/id")
    public User getUserById(@RequestParam String id) {  
        return userService.getUserById(id);
    }
}