package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import java.util.*;
import com.examly.springapp.model.*;
import com.examly.springapp.repository.*;

@Service
public class ProfileServiceImpl implements ProfileService {
private final ProfileRepo repo;
public ProfileServiceImpl(ProfileRepo repo){ this.repo = repo; }

public Profile addProfile(Profile profile){ return repo.save(profile); }
public List<Profile> getAllProfiles(){ return repo.findAll(); }
public Optional<Profile> getProfile(Long id){ return repo.findById(id); }
public Profile updateProfile(Long id, Profile profile){ profile.setId(id); return repo.save(profile); }
}
