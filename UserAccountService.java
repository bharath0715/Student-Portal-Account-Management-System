package com.examly.springapp.service;

import java.util.*;
import com.examly.springapp.model.*;

public interface UserAccountService {
UserAccount addUserAccount(UserAccount userAccount);
List<UserAccount> getAllUserAccounts();
Optional<UserAccount> getUserAccount(Long id);
UserAccount updateUserAccount(Long id, UserAccount userAccount);
}
