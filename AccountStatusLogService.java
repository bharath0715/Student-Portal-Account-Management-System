package com.examly.springapp.service;

import java.util.*;
import com.examly.springapp.model.*;

public interface AccountStatusLogService {
AccountStatusLog addAccountStatusLog(AccountStatusLog accountStatusLog);
List<AccountStatusLog> getAllAccountStatusLogs();
Optional<AccountStatusLog> getAccountStatusLog(Long id);
AccountStatusLog updateAccountStatusLog(Long id, AccountStatusLog accountStatusLog);
}
