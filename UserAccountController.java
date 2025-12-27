package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;

@RestController
@RequestMapping("/api/users")
public class UserAccountController {

    private final UserAccountRepo repo;

    public UserAccountController(UserAccountRepo repo) {
        this.repo = repo;
    }

    // Day10: CREATE USER
    @PostMapping
    public ResponseEntity<UserAccount> createUser(@RequestBody UserAccount user) {
        return ResponseEntity.ok(repo.save(user));
    }
}
