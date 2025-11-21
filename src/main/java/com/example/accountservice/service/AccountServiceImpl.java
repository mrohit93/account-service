
package com.example.accountservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.accountservice.entity.Account;
import com.example.accountservice.repository.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository repository;

    public AccountServiceImpl(AccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public Account createAccount(Account account) {
        account.setId(null);
        return repository.save(account);
    }

    @Override
    public Optional<Account> getAccountById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Account> getAllAccounts() {
        return repository.findAll();
    }

    @Override
    public Account updateAccount(Long id, Account account) {
        Optional<Account> existing = repository.findById(id);
        if (existing.isEmpty()) {
            throw new IllegalArgumentException("Account not found for id: " + id);
        }
        Account e = existing.get();
        e.setAccountHolderName(account.getAccountHolderName());
        e.setAccountType(account.getAccountType());
        e.setBalance(account.getBalance());
        return repository.save(e);
    }

    @Override
    public void deleteAccount(Long id) {
        repository.deleteById(id);
    }
}
