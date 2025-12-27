package com.examly.springapp.service;

import java.util.*;
import com.examly.springapp.model.*;

public interface RoleService {
Role addRole(Role role);
List<Role> getAllRoles();
Optional<Role> getRole(Long id);
Role updateRole(Long id, Role role);
}