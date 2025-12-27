package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    private final ProfileRepo repo;

    public ProfileController(ProfileRepo repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<Profile> addProfile(@RequestBody Profile p) {
        return new ResponseEntity<>(repo.save(p), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Profile>> getAllProfiles() {
        return ResponseEntity.ok(repo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Profile> getProfileById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Profile> updateProfile(
            @PathVariable Long id,
            @RequestBody Profile p) {

        p.setId(id);
        return ResponseEntity.ok(repo.save(p));
    }

    @GetMapping("/name/{firstName}")
    public ResponseEntity<List<Profile>> getProfilesByName(@PathVariable String firstName) {
        List<Profile> profiles = repo.findByFirstName(firstName);
        return ResponseEntity.ok(profiles);
    }

    @GetMapping("/search/{firstName}/{address}")
    public ResponseEntity<List<Profile>> getProfilesByNameAndAddress(
            @PathVariable String firstName, 
            @PathVariable String address) {
        List<Profile> profiles = repo.findByFirstNameAndAddress(firstName, address);
        return ResponseEntity.ok(profiles);
    }
}