package com.bank.banking_system.service;

import org.springframework.stereotype.Service;
import com.bank.banking_system.model.User;
import com.bank.banking_system.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User register(User user) {
        return repo.save(user);
    }

    public User findByUsername(String username) {
        return repo.findByUsername(username);
    }
}
