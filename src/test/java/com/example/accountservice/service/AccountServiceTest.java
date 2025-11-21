
package com.example.accountservice.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import com.example.accountservice.entity.Account;
import com.example.accountservice.repository.AccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class AccountServiceTest {

    @Mock
    private AccountRepository repository;

    @InjectMocks
    private AccountServiceImpl service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createAccount_success() {
        Account input = new Account(null, "Rohit", "SAVINGS", 1000.0);
        Account saved = new Account(1L, "Rohit", "SAVINGS", 1000.0);

        when(repository.save(any(Account.class))).thenReturn(saved);

        Account result = service.createAccount(input);
        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(repository, times(1)).save(any(Account.class));
    }

    @Test
    void getAccountById_found() {
        Account a = new Account(1L, "Rohit", "SAVINGS", 1000.0);
        when(repository.findById(1L)).thenReturn(Optional.of(a));

        Optional<Account> opt = service.getAccountById(1L);
        assertTrue(opt.isPresent());
        assertEquals("Rohit", opt.get().getAccountHolderName());
    }

    @Test
    void getAllAccounts_returnsList() {
        when(repository.findAll()).thenReturn(List.of(
                new Account(1L, "A", "SAV", 10.0),
                new Account(2L, "B", "CUR", 20.0)
        ));

        List<Account> list = service.getAllAccounts();
        assertEquals(2, list.size());
    }

    @Test
    void updateAccount_success() {
        Account existing = new Account(1L, "Old", "SAVINGS", 500.0);
        Account update = new Account(null, "New", "CURRENT", 1500.0);

        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(any(Account.class))).thenAnswer(i -> i.getArgument(0));

        Account res = service.updateAccount(1L, update);
        assertEquals("New", res.getAccountHolderName());
        assertEquals("CURRENT", res.getAccountType());
        assertEquals(1500.0, res.getBalance());
    }

    @Test
    void deleteAccount_callsRepository() {
        doNothing().when(repository).deleteById(1L);
        service.deleteAccount(1L);
        verify(repository, times(1)).deleteById(1L);
    }
}
