package com.bank.banking_system.service;

import org.springframework.stereotype.Service;
import com.bank.banking_system.model.*;
import com.bank.banking_system.repository.AccountRepository;

import java.util.UUID;

@Service
public class AccountService {

    private final AccountRepository repo;

    public AccountService(AccountRepository repo) {
        this.repo = repo;
    }

    public Account createAccount(User user) {
        Account acc = new Account();
        acc.setUser(user);
        acc.setBalance(0);
        acc.setAccountNumber(UUID.randomUUID().toString().substring(0, 8));
        return repo.save(acc);
    }

    public Account getAccount(String accNo) {
        return repo.findByAccountNumber(accNo);
    }
}
