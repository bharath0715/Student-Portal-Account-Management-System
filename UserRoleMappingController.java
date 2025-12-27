package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    private final UserRoleMappingRepo repo;

    public UserRoleMappingController(UserRoleMappingRepo repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<UserRoleMapping> addMapping(@RequestBody UserRoleMapping m) {
        return new ResponseEntity<>(repo.save(m), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UserRoleMapping>> getAllMappings() {
        return ResponseEntity.ok(repo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRoleMapping> getMappingById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRoleMapping> updateMapping(
            @PathVariable Long id,
            @RequestBody UserRoleMapping m) {

        m.setId(id);
        return ResponseEntity.ok(repo.save(m));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getMappingsByUserId(@PathVariable Long userId) {
        List<UserRoleMapping> mappings = repo.findByUserId(userId);
        if (mappings.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(mappings);
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<UserRoleMapping> getMappingByUserIdAndRoleId(
            @PathVariable Long userId, 
            @PathVariable Long roleId) {
        UserRoleMapping mapping = repo.findByUserIdAndRoleId(userId, roleId);
        if (mapping != null) {
            return ResponseEntity.ok(mapping);
        }
        return ResponseEntity.notFound().build();
    }
}