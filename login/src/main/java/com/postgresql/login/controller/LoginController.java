package com.postgresql.login.controller;

import com.postgresql.login.model.User;
import com.postgresql.login.repo.UserRepo;
import com.postgresql.login.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class LoginController {

    private final UserRepo repo;
    private final UserService userService;

    @Autowired
    public LoginController(UserService userService, UserRepo repo) {
        this.userService = userService;
        this.repo = repo;
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody User user) {
        String username = user.getUsername();
        Optional<User> existingUser = repo.findByUsername(username);

        if (existingUser.isPresent()) {
            return ResponseEntity.badRequest().body("User already exists! Please login instead.");
        } else {
            repo.save(user);
            return ResponseEntity.ok("Signup successful! You can now login with username: " + username);
        }
    }


    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User loginRequest) {
        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();

        Optional<User> existingUser = repo.findByUsername(username);

        if (existingUser.isPresent()) {
            if (existingUser.get().getPassword().equals(password)) {
                return ResponseEntity.ok("Login successful! Welcome, " + username);
            } else {
                return ResponseEntity.badRequest().body("Invalid password!");
            }
        } else {
            return ResponseEntity.badRequest().body("User not found! Please signup first.");
        }
    }
}