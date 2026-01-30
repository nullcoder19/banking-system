package com.bank.banking_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bank.banking_system.model.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Account findByAccountNumber(String accountNumber);
}
