package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import java.util.*;
import com.examly.springapp.model.*;
import com.examly.springapp.repository.*;
import com.examly.springapp.service.*;

@Service
public class RoleServiceImpl implements RoleService {
private final RoleRepo repo;
public RoleServiceImpl(RoleRepo repo){ this.repo = repo; }

public Role addRole(Role role){ return repo.save(role); }
public List<Role> getAllRoles(){ return repo.findAll(); }
public Optional<Role> getRole(Long id){ return repo.findById(id); }
public Role updateRole(Long id, Role role){ role.setId(id); return repo.save(role); }
}