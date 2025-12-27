package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import java.util.*;
import com.examly.springapp.model.*;
import com.examly.springapp.repository.*;

@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService {
private final UserRoleMappingRepo repo;
public UserRoleMappingServiceImpl(UserRoleMappingRepo repo){ this.repo = repo; }

public UserRoleMapping addUserRoleMapping(UserRoleMapping userRoleMapping){ return repo.save(userRoleMapping); }
public List<UserRoleMapping> getAllUserRoleMappings(){ return repo.findAll(); }
public Optional<UserRoleMapping> getUserRoleMapping(Long id){ return repo.findById(id); }
public UserRoleMapping updateUserRoleMapping(Long id, UserRoleMapping userRoleMapping){ userRoleMapping.setId(id); return repo.save(userRoleMapping); }
}
