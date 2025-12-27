package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import java.util.*;
import com.examly.springapp.model.*;
import com.examly.springapp.repository.*;

@Service
public class AccountStatusLogServiceImpl implements AccountStatusLogService {
private final AccountStatusLogRepo repo;
public AccountStatusLogServiceImpl(AccountStatusLogRepo repo){ this.repo = repo; }

public AccountStatusLog addAccountStatusLog(AccountStatusLog accountStatusLog){ return repo.save(accountStatusLog); }
public List<AccountStatusLog> getAllAccountStatusLogs(){ return repo.findAll(); }
public Optional<AccountStatusLog> getAccountStatusLog(Long id){ return repo.findById(id); }
public AccountStatusLog updateAccountStatusLog(Long id, AccountStatusLog accountStatusLog){ accountStatusLog.setId(id); return repo.save(accountStatusLog); }
}
