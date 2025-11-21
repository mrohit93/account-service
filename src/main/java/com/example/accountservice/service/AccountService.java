
package com.example.accountservice.service;

import java.util.List;
import java.util.Optional;

import com.example.accountservice.entity.Account;

public interface AccountService {
    Account createAccount(Account account);
    Optional<Account> getAccountById(Long id);
    List<Account> getAllAccounts();
    Account updateAccount(Long id, Account account);
    void deleteAccount(Long id);
}
