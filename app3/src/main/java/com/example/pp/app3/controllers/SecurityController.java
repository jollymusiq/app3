package com.example.pp.app3.controllers;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.pp.app3.model.User;
import com.example.pp.app3.repository.UserRepository;
import com.example.pp.app3.service.EmailService;
import com.example.pp.app3.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class SecurityController {
    @Autowired
    private UserService userService;
    @Autowired
    public PasswordEncoder passwordEncoder;
    @Autowired
    public UserRepository userRepository;
    @Autowired
    public AuthenticationManager authenticationManager;

    @Autowired
    public EmailService emailService;
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        String username = request.get("identifier");
        String password = request.get("password");

        try {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);
            return ResponseEntity.ok(Map.of("message", "Login successful"));

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Invalid username or password"));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String username = request.get("username");
        String password = request.get("password");
        String encodedPassword = passwordEncoder.encode(password);
        
        // Check if user already exists
        if (userRepository.findByEmail(email) == null && userRepository.findByUsername(username) == null) {
            User user = new User();
            user.setEmail(email);
            user.setUsername(username);
            user.setPassword(encodedPassword);
            user.setIsAuthenticated(false);
            
            User savedUser = userService.createUser(user);
            emailService.sendVerificationEmail(email);
            return ResponseEntity.ok(Map.of("message", "User registered successfully", "user", savedUser));
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("error", "Email or username already exists"));
        }
    }
}
