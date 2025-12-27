package com.examly.springapp.service;

import java.util.*;
import com.examly.springapp.model.*;

public interface UserRoleMappingService {
UserRoleMapping addUserRoleMapping(UserRoleMapping userRoleMapping);
List<UserRoleMapping> getAllUserRoleMappings();
Optional<UserRoleMapping> getUserRoleMapping(Long id);
UserRoleMapping updateUserRoleMapping(Long id, UserRoleMapping userRoleMapping);
}
