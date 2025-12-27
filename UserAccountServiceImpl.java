package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import java.util.*;
import com.examly.springapp.model.*;
import com.examly.springapp.repository.*;

@Service
public class UserAccountServiceImpl implements UserAccountService {
private final UserAccountRepo repo;
public UserAccountServiceImpl(UserAccountRepo repo){ this.repo = repo; }

public UserAccount addUserAccount(UserAccount userAccount){ return repo.save(userAccount); }
public List<UserAccount> getAllUserAccounts(){ return repo.findAll(); }
public Optional<UserAccount> getUserAccount(Long id){ return repo.findById(id); }
public UserAccount updateUserAccount(Long id, UserAccount userAccount){ userAccount.setId(id); return repo.save(userAccount); }
}
