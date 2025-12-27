package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.repository.AccountStatusLogRepo;

@RestController
@RequestMapping("/api/accountStatusLogs")
public class AccountStatusLogController {
private final AccountStatusLogRepo repo;
public AccountStatusLogController(AccountStatusLogRepo repo){ this.repo = repo; }

@GetMapping
public ResponseEntity<List<AccountStatusLog>> getAll(){
return ResponseEntity.ok(repo.findAll());
}
}