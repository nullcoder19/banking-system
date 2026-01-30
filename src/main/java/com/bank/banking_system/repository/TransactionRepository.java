package com.bank.banking_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bank.banking_system.model.Transaction;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByAccount_AccountNumber(String accountNumber);
}

